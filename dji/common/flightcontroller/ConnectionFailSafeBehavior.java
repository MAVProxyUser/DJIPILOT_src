package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ConnectionFailSafeBehavior extends Enum {
    private static final ConnectionFailSafeBehavior[] $VALUES;
    public static final enum ConnectionFailSafeBehavior GO_HOME;
    public static final enum ConnectionFailSafeBehavior HOVER;
    public static final enum ConnectionFailSafeBehavior LANDING;
    public static final enum ConnectionFailSafeBehavior UNKNOWN;
    private int data;

    static {
        ConnectionFailSafeBehavior.HOVER = new ConnectionFailSafeBehavior("HOVER", 0, 0);
        ConnectionFailSafeBehavior.LANDING = new ConnectionFailSafeBehavior("LANDING", 1, 1);
        ConnectionFailSafeBehavior.GO_HOME = new ConnectionFailSafeBehavior("GO_HOME", 2, 2);
        ConnectionFailSafeBehavior.UNKNOWN = new ConnectionFailSafeBehavior("UNKNOWN", 3, 0xFF);
        ConnectionFailSafeBehavior.$VALUES = new ConnectionFailSafeBehavior[]{ConnectionFailSafeBehavior.HOVER, ConnectionFailSafeBehavior.LANDING, ConnectionFailSafeBehavior.GO_HOME, ConnectionFailSafeBehavior.UNKNOWN};
    }

    private ConnectionFailSafeBehavior(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static ConnectionFailSafeBehavior find(int v) {
    }

    public int value() {
        return this.data;
    }

    public static ConnectionFailSafeBehavior valueOf(String s) {
    }

    public static ConnectionFailSafeBehavior[] values() {
        return (ConnectionFailSafeBehavior[])ConnectionFailSafeBehavior.$VALUES.clone();
    }
}

