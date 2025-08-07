package dji.common.handheldcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ControllerMode extends Enum {
    private static final ControllerMode[] $VALUES;
    public static final enum ControllerMode ONE_AXIS;
    public static final enum ControllerMode TWO_AXIS;
    public static final enum ControllerMode UNKNOWN;
    private final int value;

    static {
    }

    private ControllerMode(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static ControllerMode find(int v) {
        ControllerMode controllerMode0 = ControllerMode.UNKNOWN;
        for(int v1 = 0; v1 < ControllerMode.values().length; ++v1) {
            if(ControllerMode.values()[v1]._equals(v)) {
                return ControllerMode.values()[v1];
            }
        }
        return controllerMode0;
    }

    public int value() {
    }

    public static ControllerMode valueOf(String s) {
        return (ControllerMode)Enum.valueOf(ControllerMode.class, s);
    }

    public static ControllerMode[] values() {
    }
}

