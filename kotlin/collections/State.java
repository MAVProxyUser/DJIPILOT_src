package kotlin.collections;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
final class State extends Enum {
    public static final enum State nxk;
    public static final enum State nxl;
    public static final enum State nxm;
    public static final enum State nxn;
    private static final State[] nxo;

    static {
    }

    private State(String s, int v) {
    }

    public static State valueOf(String s) {
    }

    public static State[] values() {
    }
}

