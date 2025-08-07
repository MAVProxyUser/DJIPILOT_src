package dji.common.mission.waypointv2.Action;

public class WaypointPayloadOperationActuatorParam {
    public static final class Builder {
        private WaypointPayloadOperationParam operationParam;
        private int operationType;

        static int access$000(Builder waypointPayloadOperationActuatorParam$Builder0) {
        }

        static WaypointPayloadOperationParam access$100(Builder waypointPayloadOperationActuatorParam$Builder0) {
            return waypointPayloadOperationActuatorParam$Builder0.operationParam;
        }

        public WaypointPayloadOperationActuatorParam build() {
        }

        public Builder setOperationParam(WaypointPayloadOperationParam waypointPayloadOperationParam0) {
        }

        public Builder setOperationType(int v) {
        }
    }

    private final int operation;
    private final WaypointPayloadOperationParam operationParam;

    private WaypointPayloadOperationActuatorParam(Builder waypointPayloadOperationActuatorParam$Builder0) {
    }

    WaypointPayloadOperationActuatorParam(Builder waypointPayloadOperationActuatorParam$Builder0, dji.common.mission.waypointv2.Action.WaypointPayloadOperationActuatorParam.1 waypointPayloadOperationActuatorParam$10) {
        this(waypointPayloadOperationActuatorParam$Builder0);
    }

    public int getOperation() {
    }

    public WaypointPayloadOperationParam getOperationParam() {
    }

    class dji.common.mission.waypointv2.Action.WaypointPayloadOperationActuatorParam.1 {
    }

}

