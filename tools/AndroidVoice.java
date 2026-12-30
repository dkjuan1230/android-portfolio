package portfolio;

import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/** Call capture on a worker after RECORD_AUDIO permission. No network access. */
public final class AndroidVoice {
    private AndroidVoice() {}
    public interface Meter { void update(long millis, double dbfs); }
    public interface Recognizer { String transcribe(File wav) throws IOException; }

    public static File capture(File cache, AtomicBoolean stop, Meter meter) throws IOException {
        int rate = 16000, mono = AudioFormat.CHANNEL_IN_MONO, pcm = AudioFormat.ENCODING_PCM_16BIT;
        int min = AudioRecord.getMinBufferSize(rate, mono, pcm);
        if (min <= 0) throw new IOException("16 kHz mono unavailable");
        AudioRecord mic = new AudioRecord(MediaRecorder.AudioSource.MIC, rate, mono, pcm,
                Math.max(min, 6400));
        try (VoiceClip clip = new VoiceClip(cache, rate)) {
            if (mic.getState() != AudioRecord.STATE_INITIALIZED) throw new IOException("Mic unavailable");
            mic.startRecording();
            if (mic.getRecordingState() != AudioRecord.RECORDSTATE_RECORDING)
                throw new IOException("Recording failed");
            short[] samples = new short[800];
            int remaining = rate * 60;
            while (!stop.get() && remaining > 0) {
                int n = mic.read(samples, 0, Math.min(samples.length, remaining));
                if (n <= 0) throw new IOException("Read failed: " + n);
                double level = clip.append(samples, n);
                meter.update(clip.durationMillis(), level);
                remaining -= n;
            }
            if (remaining == rate * 60) throw new IOException("Empty recording");
            return clip.finish();
        } finally {
            mic.release();
        }
    }

    /** Prepare local voice, effects or looping background audio; caller owns release(). */
    public static MediaPlayer prepare(File file, boolean loop, float volume) throws IOException {
        MediaPlayer player = new MediaPlayer();
        try {
            player.setDataSource(file.getAbsolutePath());
            player.setLooping(loop);
            player.setVolume(volume, volume);
            player.prepare();
            return player;
        } catch (IOException | RuntimeException e) {
            player.release();
            throw e;
        }
    }
}
