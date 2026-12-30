package portfolio;

/**
 * One instance per device, serialized on the caller's event loop.
 * Route every callback with the token issued to that operation.
 */
public final class DeviceSession {
    public enum Stage { IDLE, BLUETOOTH, WIFI, MQTT, ONLINE, BACKOFF, FAILED }
    public interface Driver {
        void start(Stage step, long token);
        void schedule(long token, int milliseconds);
        void disconnect();
    }
    private final Driver driver;
    private Stage stage = Stage.IDLE;
    private long token, firstLink;
    private int failures;

    public DeviceSession(Driver driver) { this.driver = driver; }
    public Stage stage() { return stage; }

    public void connect() {
        if (stage != Stage.IDLE && stage != Stage.FAILED) return;
        failures = 0;
        begin(Stage.BLUETOOTH);
    }

    private void begin(Stage next) {
        stage = next;
        long id = ++token;
        if (next == Stage.BLUETOOTH) firstLink = id;
        driver.schedule(id, 15000);
        driver.start(next, id);
    }

    public void ready(long id) {
        if (id != token) return;
        switch (stage) {
            case BLUETOOTH: begin(Stage.WIFI); break;
            case WIFI: begin(Stage.MQTT); break;
            case MQTT: stage = Stage.ONLINE; failures = 0; break;
            default: break;
        }
    }

    public void timer(long id) {
        if (id != token) return;
        switch (stage) {
            case BACKOFF: begin(Stage.BLUETOOTH); break;
            case BLUETOOTH: case WIFI: case MQTT: lost(id, true); break;
            default: break;
        }
    }

    /** Accept loss from any active link in this connection attempt. */
    public void lost(long id, boolean retryable) {
        if (id < firstLink || id > token || stage == Stage.IDLE || stage == Stage.BACKOFF || stage == Stage.FAILED) return;
        long next = ++token;
        stage = retryable && ++failures <= 4 ? Stage.BACKOFF : Stage.FAILED;
        driver.disconnect();
        if (stage == Stage.BACKOFF) driver.schedule(next, 1000 << (failures - 1));
    }

    public void stop() {
        ++token;
        stage = Stage.IDLE;
        driver.disconnect();
    }
}
