package dji.common.flightcontroller.adsb;

import dji.midware.data.model.P3.DataADSBGetPushWarning.DJIWarningType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AirSenseWarningLevel extends Enum {
    private static final AirSenseWarningLevel[] $VALUES;
    public static final enum AirSenseWarningLevel LEVEL_0;
    public static final enum AirSenseWarningLevel LEVEL_1;
    public static final enum AirSenseWarningLevel LEVEL_2;
    public static final enum AirSenseWarningLevel LEVEL_3;
    public static final enum AirSenseWarningLevel LEVEL_4;
    public static final enum AirSenseWarningLevel UNKNOWN;
    private DJIWarningType type;

    static {
    }

    private AirSenseWarningLevel(String s, int v, DJIWarningType dataADSBGetPushWarning$DJIWarningType0) {
    }

    private boolean belongsTo(DJIWarningType dataADSBGetPushWarning$DJIWarningType0) {
    }

    public static AirSenseWarningLevel find(DJIWarningType dataADSBGetPushWarning$DJIWarningType0) {
    }

    public int value() {
    }

    public static AirSenseWarningLevel valueOf(String s) {
    }

    public static AirSenseWarningLevel[] values() {
    }
}

