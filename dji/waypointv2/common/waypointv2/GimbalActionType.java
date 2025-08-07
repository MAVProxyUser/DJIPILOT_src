package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GimbalActionType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum GimbalActionType AircraftControlGimbal;
    public static final enum GimbalActionType GimbalActionTypeUnknown;
    public static final enum GimbalActionType RotateGimbal;
    private static final GimbalActionType[] nhv;
    private final int value;

    static {
    }

    private GimbalActionType(String s, int v, int v1) {
    }

    public static GimbalActionType fromValue(int v) {
        switch(v) {
            case 0: {
                return GimbalActionType.GimbalActionTypeUnknown;
            }
            case 1: {
                return GimbalActionType.RotateGimbal;
            }
            case 2: {
                return GimbalActionType.AircraftControlGimbal;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static GimbalActionType valueOf(String s) {
    }

    public static GimbalActionType[] values() {
    }
}

