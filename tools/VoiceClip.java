package portfolio;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.File;
import java.io.Closeable;

/** Worker-thread sink for mono PCM16. Only finish() commits a playable clip. */
public final class VoiceClip implements Closeable {
    private final File temp;
    private final RandomAccessFile out;
    private final int rate;
    private long frames;
    private boolean closed;
    private final byte[] buffer = new byte[8192];

    public VoiceClip(File cache, int sampleRate) throws IOException {
        if (sampleRate < 8000 || sampleRate > 192000) throw new IllegalArgumentException();
        rate = sampleRate;
        temp = File.createTempFile("voice-", ".part", cache);
        try {
            out = new RandomAccessFile(temp, "rw");
        } catch (IOException e) {
            temp.delete();
            throw e;
        }
    }

    public long durationMillis() { return frames * 1000 / rate; }

    /** RMS in dBFS for this block, floored at -96. */
    public double append(short[] samples, int count) throws IOException {
        if (closed) throw new IllegalStateException();
        if (count <= 0 || count > samples.length || (frames + count)*2 > 0xffffffffL - 36)
            throw new IllegalArgumentException();
        long energy = 0;
        out.seek(44 + frames * 2);
        for (int start = 0; start < count;) {
            int size = Math.min(count - start, buffer.length / 2);
            for (int i = 0; i < size; i++) {
                int v = samples[start++];
                energy += (long)v * v;
                buffer[2*i] = (byte)v;
                buffer[2*i+1] = (byte)(v >> 8);
            }
            out.write(buffer, 0, size * 2);
        }
        frames += count;
        return Math.max(-96, 10 * Math.log10((double)energy / count / 1073741824));
    }

    private void le(int value) throws IOException { out.writeInt(Integer.reverseBytes(value)); }

    public File finish() throws IOException {
        if (closed || frames == 0) throw new IllegalStateException();
        int bytes = (int)(frames * 2);
        out.setLength(44 + frames * 2);
        out.seek(0);
        out.writeBytes("RIFF"); le(36 + bytes);
        out.writeBytes("WAVEfmt "); le(16);
        le(0x00010001); // PCM, one channel
        le(rate); le(rate * 2);
        le(0x00100002); // block alignment 2, sample width 16
        out.writeBytes("data"); le(bytes);
        out.close();
        File wav = new File(temp.getPath().replaceFirst("[.]part$", ".wav"));
        if (wav.exists() || !temp.renameTo(wav)) throw new IOException("Cannot publish clip");
        closed = true;
        return wav;
    }

    @Override public void close() throws IOException {
        if (!closed) {
            closed = true;
            try { out.close(); } finally { temp.delete(); }
        }
    }
}
