package dji.midware.data.manager.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataCameraEvent extends Enum {
    public static final enum DataCameraEvent ConnectLose;
    public static final enum DataCameraEvent ConnectOK;
    private static final DataCameraEvent[] kgQ;

    static {
    }

    private DataCameraEvent(String s, int v) {
        super(s, v);
    }

    public static DataCameraEvent valueOf(String s) {
    }

    public static DataCameraEvent[] values() {
    }
}

