package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ConnectToMasterResult extends Enum {
    private static final ConnectToMasterResult[] $VALUES;
    public static final enum ConnectToMasterResult ACCEPTED;
    public static final enum ConnectToMasterResult MAXIMUM_CAPACITY;
    public static final enum ConnectToMasterResult PASSWORD_ERROR;
    public static final enum ConnectToMasterResult REJECTED;
    public static final enum ConnectToMasterResult TIMEOUT;
    public static final enum ConnectToMasterResult UNKNOWN;
    private int value;

    static {
    }

    private ConnectToMasterResult(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static ConnectToMasterResult find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static ConnectToMasterResult valueOf(String s) {
    }

    public static ConnectToMasterResult[] values() {
        return (ConnectToMasterResult[])ConnectToMasterResult.$VALUES.clone();
    }
}

