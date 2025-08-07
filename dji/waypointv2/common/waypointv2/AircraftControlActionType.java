package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AircraftControlActionType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum AircraftControlActionType AircraftControlActionTypeUnknown;
    public static final enum AircraftControlActionType RotateYaw;
    public static final enum AircraftControlActionType StartStopFly;
    private static final AircraftControlActionType[] nhq;
    private final int value;

    static {
    }

    private AircraftControlActionType(String s, int v, int v1) {
    }

    public static AircraftControlActionType fromValue(int v) {
        switch(v) {
            case 0: {
                return AircraftControlActionType.AircraftControlActionTypeUnknown;
            }
            case 1: {
                return AircraftControlActionType.RotateYaw;
            }
            case 2: {
                return AircraftControlActionType.StartStopFly;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static AircraftControlActionType valueOf(String s) {
        return (AircraftControlActionType)Enum.valueOf(AircraftControlActionType.class, s);
    }

    public static AircraftControlActionType[] values() {
    }
}

