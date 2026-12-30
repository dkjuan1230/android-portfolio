package portfolio;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import static portfolio.DeviceSession.Stage.*;

public final class Checks implements DeviceSession.Driver {
    private long id;
    private int delay;
    private int starts;
    public void schedule(long next, int ms) { id = next; delay = ms; }
    public void start(DeviceSession.Stage s, long current) { check(current == id); starts++; }
    public void disconnect() {}

    private static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    private void devices() {
        DeviceSession s = new DeviceSession(this);
        s.connect();
        long ble = id;
        s.connect();
        check(starts == 1 && delay == 15000);
        s.ready(ble);
        s.ready(ble);
        check(s.stage() == WIFI);
        s.ready(id);
        check(s.stage() == MQTT);
        s.ready(id);
        s.timer(id);
        check(s.stage() == ONLINE);
        s.lost(ble, true);
        check(s.stage() == BACKOFF && delay == 1000);
        long pending = id;
        s.stop();
        s.timer(pending);
        check(s.stage() == IDLE);
        s.connect();
        s.lost(ble, true);
        check(s.stage() == BLUETOOTH);
        for (int i = 0; i < 4; i++) {
            long old = id;
            s.timer(id);
            check(delay == (1000 << i));
            s.ready(old);
            check(s.stage() == BACKOFF);
            s.timer(id);
        }
        s.timer(id);
        check(s.stage() == FAILED);
        s.connect();
        s.lost(id, false);
        check(s.stage() == FAILED);
    }

    public static void main(String[] args) throws Exception {
        new Checks().devices();
        File dir = Files.createTempDirectory("clip-test").toFile();
        try (VoiceClip c = new VoiceClip(dir, 16000)) {
            try { c.finish(); throw new AssertionError(); } catch (IllegalStateException expected) {}
            check(c.append(new short[8000], 8000) == -96);
        }
        check(dir.list().length == 0);
        File wav;
        try (VoiceClip c = new VoiceClip(dir, 16000)) {
            short[] block = new short[16001];
            java.util.Arrays.fill(block, Short.MIN_VALUE);
            check(c.append(block, 16000) == 0 && c.durationMillis() == 1000);
            check(Math.abs(c.append(new short[]{16384}, 1) + 6.0206) < 0.001);
            wav = c.finish();
        }
        byte[] data = Files.readAllBytes(wav.toPath());
        ByteBuffer b = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
        check(new String(data, 0, 4, "US-ASCII").equals("RIFF"));
        check(b.getInt(4) == data.length - 8 && b.getInt(24) == 16000);
        check(b.getInt(40) == 32002 && b.getShort(44) == Short.MIN_VALUE);
        check(b.getShort(data.length - 2) == 16384);
        check(wav.delete() && dir.delete());
        System.out.println("VoiceClip and DeviceSession checks passed");
    }
}
