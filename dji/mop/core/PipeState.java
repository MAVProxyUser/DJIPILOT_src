package dji.mop.core;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PipeState extends Enum {
    public static final enum PipeState CONNECTED;
    public static final enum PipeState DESTROY;
    public static final enum PipeState NOT_CONNECT;
    private static final PipeState[] ltl;

    static {
    }

    private PipeState(String s, int v) {
    }

    public static PipeState valueOf(String s) {
        return (PipeState)Enum.valueOf(PipeState.class, s);
    }

    public static PipeState[] values() {
        return (PipeState[])PipeState.ltl.clone();
    }
}

