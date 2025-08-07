package dji.internal.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataSyncCmdType extends Enum {
    public static final enum DataSyncCmdType DATA_SYNC;
    public static final enum DataSyncCmdType KEY_SYNC;
    public static final enum DataSyncCmdType UNKNOWN;
    private static final DataSyncCmdType[] jHg;
    private int type;

    static {
    }

    private DataSyncCmdType(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static DataSyncCmdType find(int v) {
    }

    public int value() {
    }

    public static DataSyncCmdType valueOf(String s) {
    }

    public static DataSyncCmdType[] values() {
        return (DataSyncCmdType[])DataSyncCmdType.jHg.clone();
    }
}

