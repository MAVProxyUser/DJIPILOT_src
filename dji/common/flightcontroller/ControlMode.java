package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ControlMode extends Enum {
    private static final ControlMode[] $VALUES;
    public static final enum ControlMode MANUAL;
    public static final enum ControlMode SMART;
    public static final enum ControlMode UNKNOWN;
    private int data;

    static {
        ControlMode.MANUAL = new ControlMode("MANUAL", 0, 0);
        ControlMode.SMART = new ControlMode("SMART", 1, 2);
        ControlMode.UNKNOWN = new ControlMode("UNKNOWN", 2, 0xFF);
        ControlMode.$VALUES = new ControlMode[]{ControlMode.MANUAL, ControlMode.SMART, ControlMode.UNKNOWN};
    }

    private ControlMode(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static ControlMode find(int v) {
        ControlMode controlMode0 = ControlMode.UNKNOWN;
        for(int v1 = 0; v1 < ControlMode.values().length; ++v1) {
            if(ControlMode.values()[v1]._equals(v)) {
                return ControlMode.values()[v1];
            }
        }
        return controlMode0;
    }

    public int value() {
    }

    public static ControlMode valueOf(String s) {
    }

    public static ControlMode[] values() {
    }
}

