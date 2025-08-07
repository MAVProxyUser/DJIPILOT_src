package dji.common.flightcontroller.rtk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NetworkServiceAccountState extends Enum {
    private static final NetworkServiceAccountState[] $VALUES;
    public static final enum NetworkServiceAccountState BOUND;
    public static final enum NetworkServiceAccountState NOT_PURCHASED;
    public static final enum NetworkServiceAccountState UNBOUND;
    public static final enum NetworkServiceAccountState UNKNOWN;
    private final int value;

    static {
    }

    private NetworkServiceAccountState(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static NetworkServiceAccountState find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static NetworkServiceAccountState valueOf(String s) {
        return (NetworkServiceAccountState)Enum.valueOf(NetworkServiceAccountState.class, s);
    }

    public static NetworkServiceAccountState[] values() {
    }
}

