package dji.common.remotecontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PIPPosition extends Enum {
    private static final PIPPosition[] $VALUES;
    public static final enum PIPPosition BOTTOM_LEFT;
    public static final enum PIPPosition BOTTOM_RIGHT;
    public static final enum PIPPosition TOP_LEFT;
    public static final enum PIPPosition TOP_RIGHT;
    public static final enum PIPPosition UNKNOWN;
    private int value;

    static {
    }

    private PIPPosition(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static PIPPosition find(int v) {
    }

    public int value() {
    }

    public static PIPPosition valueOf(String s) {
        return (PIPPosition)Enum.valueOf(PIPPosition.class, s);
    }

    public static PIPPosition[] values() {
    }
}

