package dji.common.mission.waypointv2.Action;

import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2TurnMode;

public class WaypointAircraftControlRotateYawParam {
    public static final class Builder {
        private WaypointV2TurnMode direction;
        private boolean isRelative;
        private float yawAngle;

        static boolean access$000(Builder waypointAircraftControlRotateYawParam$Builder0) {
        }

        static WaypointV2TurnMode access$100(Builder waypointAircraftControlRotateYawParam$Builder0) {
            return waypointAircraftControlRotateYawParam$Builder0.direction;
        }

        static float access$200(Builder waypointAircraftControlRotateYawParam$Builder0) {
        }

        public WaypointAircraftControlRotateYawParam build() {
        }

        public Builder setDirection(WaypointV2TurnMode waypointV2MissionTypes$WaypointV2TurnMode0) {
        }

        public Builder setRelative(boolean z) {
        }

        public Builder setYawAngle(float f) {
            this.yawAngle = f;
            return this;
        }
    }

    private WaypointV2TurnMode direction;
    private final boolean isRelative;
    private final float yawAngle;

    private WaypointAircraftControlRotateYawParam(Builder waypointAircraftControlRotateYawParam$Builder0) {
    }

    WaypointAircraftControlRotateYawParam(Builder waypointAircraftControlRotateYawParam$Builder0, dji.common.mission.waypointv2.Action.WaypointAircraftControlRotateYawParam.1 waypointAircraftControlRotateYawParam$10) {
    }

    public WaypointV2TurnMode getDirection() {
    }

    public float getYawAngle() {
    }

    public boolean isRelative() {
    }

    class dji.common.mission.waypointv2.Action.WaypointAircraftControlRotateYawParam.1 {
    }

}

