package dji.common.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MotorControlPreset extends Enum {
    private static final MotorControlPreset[] $VALUES;
    public static final enum MotorControlPreset DSLR;
    public static final enum MotorControlPreset MIRRORLESS;
    public static final enum MotorControlPreset RED;

    static {
        MotorControlPreset.RED = new MotorControlPreset("RED", 0);
        MotorControlPreset.DSLR = new MotorControlPreset("DSLR", 1);
        MotorControlPreset.MIRRORLESS = new MotorControlPreset("MIRRORLESS", 2);
        MotorControlPreset.$VALUES = new MotorControlPreset[]{MotorControlPreset.RED, MotorControlPreset.DSLR, MotorControlPreset.MIRRORLESS};
    }

    private MotorControlPreset(String s, int v) {
    }

    public static MotorControlPreset valueOf(String s) {
    }

    public static MotorControlPreset[] values() {
    }
}

