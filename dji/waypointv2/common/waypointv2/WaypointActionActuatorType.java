package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WaypointActionActuatorType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum WaypointActionActuatorType ActuatorTypUnknown;
    public static final enum WaypointActionActuatorType AircraftControl;
    public static final enum WaypointActionActuatorType Camera;
    public static final enum WaypointActionActuatorType Gimbal;
    public static final enum WaypointActionActuatorType Navigation;
    public static final enum WaypointActionActuatorType PayloadControl;
    public static final enum WaypointActionActuatorType Spray;
    private static final WaypointActionActuatorType[] nhE;
    private final int value;

    static {
    }

    private WaypointActionActuatorType(String s, int v, int v1) {
    }

    public static WaypointActionActuatorType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static WaypointActionActuatorType valueOf(String s) {
    }

    public static WaypointActionActuatorType[] values() {
    }
}

