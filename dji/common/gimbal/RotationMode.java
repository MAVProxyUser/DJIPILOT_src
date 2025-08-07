package dji.common.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RotationMode extends Enum {
    private static final RotationMode[] $VALUES;
    public static final enum RotationMode ABSOLUTE_ANGLE;
    public static final enum RotationMode RELATIVE_ANGLE;
    public static final enum RotationMode SPEED;

    static {
        RotationMode.RELATIVE_ANGLE = new RotationMode("RELATIVE_ANGLE", 0);
        RotationMode.ABSOLUTE_ANGLE = new RotationMode("ABSOLUTE_ANGLE", 1);
        RotationMode.SPEED = new RotationMode("SPEED", 2);
        RotationMode.$VALUES = new RotationMode[]{RotationMode.RELATIVE_ANGLE, RotationMode.ABSOLUTE_ANGLE, RotationMode.SPEED};
    }

    private RotationMode(String s, int v) {
    }

    public static RotationMode valueOf(String s) {
        return (RotationMode)Enum.valueOf(RotationMode.class, s);
    }

    public static RotationMode[] values() {
    }
}

