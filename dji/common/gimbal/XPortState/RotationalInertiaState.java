package dji.common.gimbal.XPortState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RotationalInertiaState extends Enum {
    private static final RotationalInertiaState[] $VALUES;
    public static final enum RotationalInertiaState NORMAL;
    public static final enum RotationalInertiaState SMALLER;
    public static final enum RotationalInertiaState TOO_LARGER;
    public static final enum RotationalInertiaState UNKNOWN;
    private final int data;

    static {
    }

    private RotationalInertiaState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.data == v;
    }

    public static RotationalInertiaState find(int v) {
    }

    public int value() {
    }

    public static RotationalInertiaState valueOf(String s) {
    }

    public static RotationalInertiaState[] values() {
    }
}

