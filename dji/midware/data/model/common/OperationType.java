package dji.midware.data.model.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OperationType extends Enum {
    public static final enum OperationType GET;
    public static final enum OperationType SET;
    private static final OperationType[] kHH;
    private int type;

    static {
    }

    private OperationType(String s, int v, int v1) {
    }

    public int value() {
        return this.type;
    }

    public static OperationType valueOf(String s) {
    }

    public static OperationType[] values() {
    }
}

