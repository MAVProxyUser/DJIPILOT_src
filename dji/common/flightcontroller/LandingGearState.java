package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LandingGearState extends Enum {
    private static final LandingGearState[] $VALUES;
    public static final enum LandingGearState DEPLOYED;
    public static final enum LandingGearState DEPLOYING;
    public static final enum LandingGearState RETRACTED;
    public static final enum LandingGearState RETRACTING;
    public static final enum LandingGearState STOPPED;
    public static final enum LandingGearState UNKNOWN;
    private byte _value;

    static {
        LandingGearState.UNKNOWN = new LandingGearState("UNKNOWN", 0, 0);
        LandingGearState.DEPLOYED = new LandingGearState("DEPLOYED", 1, 1);
        LandingGearState.RETRACTED = new LandingGearState("RETRACTED", 2, 3);
        LandingGearState.DEPLOYING = new LandingGearState("DEPLOYING", 3, 2);
        LandingGearState.RETRACTING = new LandingGearState("RETRACTING", 4, 4);
        LandingGearState.STOPPED = new LandingGearState("STOPPED", 5, 5);
        LandingGearState.$VALUES = new LandingGearState[]{LandingGearState.UNKNOWN, LandingGearState.DEPLOYED, LandingGearState.RETRACTED, LandingGearState.DEPLOYING, LandingGearState.RETRACTING, LandingGearState.STOPPED};
    }

    private LandingGearState(String s, int v, byte b) {
    }

    public boolean _equals(byte b) {
    }

    public static LandingGearState find(byte b) {
    }

    public byte value() {
    }

    public static LandingGearState valueOf(String s) {
        return (LandingGearState)Enum.valueOf(LandingGearState.class, s);
    }

    public static LandingGearState[] values() {
    }
}

