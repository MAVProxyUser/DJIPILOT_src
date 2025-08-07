package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SDRInterferedTerminal extends Enum {
    private static final SDRInterferedTerminal[] $VALUES;
    public static final enum SDRInterferedTerminal Ground;
    public static final enum SDRInterferedTerminal Non;
    public static final enum SDRInterferedTerminal UAV;
    private int value;

    static {
    }

    private SDRInterferedTerminal(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static SDRInterferedTerminal find(int v) {
        SDRInterferedTerminal sDRInterferedTerminal0 = SDRInterferedTerminal.Non;
        for(int v1 = 0; v1 < SDRInterferedTerminal.values().length; ++v1) {
            if(SDRInterferedTerminal.values()[v1]._equals(v)) {
                return SDRInterferedTerminal.values()[v1];
            }
        }
        return sDRInterferedTerminal0;
    }

    public int value() {
    }

    public static SDRInterferedTerminal valueOf(String s) {
    }

    public static SDRInterferedTerminal[] values() {
    }
}

