package dji.common.flightcontroller.virtualstick;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RollPitchControlMode extends Enum {
    private static final RollPitchControlMode[] $VALUES;
    public static final enum RollPitchControlMode ANGLE;
    public static final enum RollPitchControlMode VELOCITY;
    private int data;

    static {
    }

    private RollPitchControlMode(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static RollPitchControlMode find(int v) {
        RollPitchControlMode rollPitchControlMode0 = RollPitchControlMode.ANGLE;
        for(int v1 = 0; v1 < RollPitchControlMode.values().length; ++v1) {
            if(RollPitchControlMode.values()[v1]._equals(v)) {
                return RollPitchControlMode.values()[v1];
            }
        }
        return rollPitchControlMode0;
    }

    public int value() {
    }

    public static RollPitchControlMode valueOf(String s) {
        return (RollPitchControlMode)Enum.valueOf(RollPitchControlMode.class, s);
    }

    public static RollPitchControlMode[] values() {
        return (RollPitchControlMode[])RollPitchControlMode.$VALUES.clone();
    }
}

