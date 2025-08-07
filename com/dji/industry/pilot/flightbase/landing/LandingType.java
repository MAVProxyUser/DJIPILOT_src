package com.dji.industry.pilot.flightbase.landing;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LandingType extends Enum {
    public static final enum LandingType CHANNEL_UNKNOWN;
    public static final enum LandingType COMMOM_LANDING;
    public static final enum LandingType DISMISS_LANDING;
    public static final enum LandingType FORCE_HEIGHT_LANDING;
    public static final enum LandingType MOTOR_STOP_LANDING;
    private int _value;
    private static final LandingType[] dBt;

    static {
        LandingType.COMMOM_LANDING = new LandingType("COMMOM_LANDING", 0, 0);
        LandingType.FORCE_HEIGHT_LANDING = new LandingType("FORCE_HEIGHT_LANDING", 1, 1);
        LandingType.DISMISS_LANDING = new LandingType("DISMISS_LANDING", 2, 2);
        LandingType.MOTOR_STOP_LANDING = new LandingType("MOTOR_STOP_LANDING", 3, 3);
        LandingType.CHANNEL_UNKNOWN = new LandingType("CHANNEL_UNKNOWN", 4, 0xFF);
        LandingType.dBt = new LandingType[]{LandingType.COMMOM_LANDING, LandingType.FORCE_HEIGHT_LANDING, LandingType.DISMISS_LANDING, LandingType.MOTOR_STOP_LANDING, LandingType.CHANNEL_UNKNOWN};
    }

    private LandingType(String s, int v, int v1) {
    }

    public int value() {
    }

    public static LandingType valueOf(String s) {
    }

    public static LandingType[] values() {
        return (LandingType[])LandingType.dBt.clone();
    }
}

