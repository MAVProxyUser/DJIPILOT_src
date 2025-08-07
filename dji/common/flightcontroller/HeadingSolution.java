package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HeadingSolution extends Enum {
    private static final HeadingSolution[] $VALUES;
    public static final enum HeadingSolution FIXED_POINT;
    public static final enum HeadingSolution FLOAT;
    public static final enum HeadingSolution NONE;
    public static final enum HeadingSolution SINGLE_POINT;
    public static final enum HeadingSolution UNKNOWN;
    private int data;

    static {
    }

    private HeadingSolution(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static HeadingSolution find(int v) {
    }

    public int value() {
    }

    public static HeadingSolution valueOf(String s) {
    }

    public static HeadingSolution[] values() {
    }
}

