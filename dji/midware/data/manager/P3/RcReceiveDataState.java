package dji.midware.data.manager.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RcReceiveDataState extends Enum {
    public static final enum RcReceiveDataState ABNORMAL;
    public static final enum RcReceiveDataState NORMAL;
    private static final RcReceiveDataState[] khh;

    static {
    }

    private RcReceiveDataState(String s, int v) {
    }

    public static RcReceiveDataState valueOf(String s) {
    }

    public static RcReceiveDataState[] values() {
        return (RcReceiveDataState[])RcReceiveDataState.khh.clone();
    }
}

