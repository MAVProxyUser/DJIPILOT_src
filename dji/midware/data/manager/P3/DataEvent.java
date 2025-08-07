package dji.midware.data.manager.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataEvent extends Enum {
    public static final enum DataEvent ConnectLose;
    public static final enum DataEvent ConnectOK;
    private static final DataEvent[] kgR;

    static {
        DataEvent.ConnectLose = new DataEvent("ConnectLose", 0);
        DataEvent.ConnectOK = new DataEvent("ConnectOK", 1);
        DataEvent.kgR = new DataEvent[]{DataEvent.ConnectLose, DataEvent.ConnectOK};
    }

    private DataEvent(String s, int v) {
    }

    public static DataEvent valueOf(String s) {
    }

    public static DataEvent[] values() {
    }
}

