package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WaypointType CurvatureBreakStop;
    public static final enum WaypointType CurvatureContinuousPassed;
    public static final enum WaypointType CurvatureContinuousStop;
    public static final enum WaypointType CurvatureCoordinateTurning;
    public static final enum WaypointType StraightIn;
    public static final enum WaypointType StraightOut;
    private static final WaypointType[] nhJ;
    private final int value;

    static {
        WaypointType.CurvatureContinuousPassed = new WaypointType("CurvatureContinuousPassed", 0, 0);
        WaypointType.CurvatureContinuousStop = new WaypointType("CurvatureContinuousStop", 1, 1);
        WaypointType.CurvatureBreakStop = new WaypointType("CurvatureBreakStop", 2, 2);
        WaypointType.CurvatureCoordinateTurning = new WaypointType("CurvatureCoordinateTurning", 3, 3);
        WaypointType.StraightIn = new WaypointType("StraightIn", 4, 4);
        WaypointType.StraightOut = new WaypointType("StraightOut", 5, 5);
        WaypointType.nhJ = new WaypointType[]{WaypointType.CurvatureContinuousPassed, WaypointType.CurvatureContinuousStop, WaypointType.CurvatureBreakStop, WaypointType.CurvatureCoordinateTurning, WaypointType.StraightIn, WaypointType.StraightOut};
        WaypointType.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(WaypointType.class);
    }

    private WaypointType(String s, int v, int v1) {
    }

    public static WaypointType fromValue(int v) {
        switch(v) {
            case 0: {
                return WaypointType.CurvatureContinuousPassed;
            }
            case 1: {
                return WaypointType.CurvatureContinuousStop;
            }
            case 2: {
                return WaypointType.CurvatureBreakStop;
            }
            case 3: {
                return WaypointType.CurvatureCoordinateTurning;
            }
            case 4: {
                return WaypointType.StraightIn;
            }
            case 5: {
                return WaypointType.StraightOut;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static WaypointType valueOf(String s) {
    }

    public static WaypointType[] values() {
    }
}

