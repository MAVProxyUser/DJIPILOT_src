package dji.common.mission.waypointv2.Action;

import dji.common.gimbal.Rotation;

public class WaypointGimbalActuatorParam {
    public static final class Builder {
        private GimbalOperationType operationType;
        private Rotation rotation;

        static GimbalOperationType access$000(Builder waypointGimbalActuatorParam$Builder0) {
        }

        static Rotation access$100(Builder waypointGimbalActuatorParam$Builder0) {
        }

        public WaypointGimbalActuatorParam build() {
            return new WaypointGimbalActuatorParam(this, null);
        }

        public Builder operationType(GimbalOperationType actionTypes$GimbalOperationType0) {
        }

        public Builder rotation(Rotation rotation0) {
        }
    }

    private GimbalOperationType operationType;
    private Rotation rotation;

    private WaypointGimbalActuatorParam(Builder waypointGimbalActuatorParam$Builder0) {
        this.operationType = Builder.access$000(waypointGimbalActuatorParam$Builder0);
        this.rotation = Builder.access$100(waypointGimbalActuatorParam$Builder0);
    }

    WaypointGimbalActuatorParam(Builder waypointGimbalActuatorParam$Builder0, dji.common.mission.waypointv2.Action.WaypointGimbalActuatorParam.1 waypointGimbalActuatorParam$10) {
    }

    public GimbalOperationType getOperationType() {
    }

    public Rotation getRotation() {
    }

    class dji.common.mission.waypointv2.Action.WaypointGimbalActuatorParam.1 {
    }

}

