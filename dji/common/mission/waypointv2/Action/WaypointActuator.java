package dji.common.mission.waypointv2.Action;

public class WaypointActuator {
    public static final class Builder {
        private int actuatorIndex;
        private ActionActuatorType actuatorType;
        private WaypointAircraftControlParam aircraftControlActuatorParam;
        private WaypointCameraActuatorParam cameraActuatorParam;
        private WaypointGimbalActuatorParam gimbalActuatorParam;
        private WaypointNavigationActionParam navigationActionParam;
        private WaypointPayloadOperationActuatorParam payloadActuatorParam;
        private int subActuatorIndex;

        static ActionActuatorType access$000(Builder waypointActuator$Builder0) {
        }

        static int access$200(Builder waypointActuator$Builder0) {
        }

        static WaypointCameraActuatorParam access$300(Builder waypointActuator$Builder0) {
        }

        static WaypointGimbalActuatorParam access$400(Builder waypointActuator$Builder0) {
        }

        static WaypointAircraftControlParam access$500(Builder waypointActuator$Builder0) {
        }

        static WaypointPayloadOperationActuatorParam access$600(Builder waypointActuator$Builder0) {
        }

        static WaypointNavigationActionParam access$700(Builder waypointActuator$Builder0) {
        }

        public WaypointActuator build() {
        }

        public Builder setActuatorIndex(int v) {
            this.actuatorIndex = v;
            return this;
        }

        public Builder setActuatorType(ActionActuatorType actionTypes$ActionActuatorType0) {
        }

        public Builder setAircraftControlActuatorParam(WaypointAircraftControlParam waypointAircraftControlParam0) {
        }

        public Builder setCameraActuatorParam(WaypointCameraActuatorParam waypointCameraActuatorParam0) {
        }

        public Builder setGimbalActuatorParam(WaypointGimbalActuatorParam waypointGimbalActuatorParam0) {
        }

        public Builder setNavigationActionParam(WaypointNavigationActionParam waypointNavigationActionParam0) {
        }

        public Builder setPayloadActuatorParam(WaypointPayloadOperationActuatorParam waypointPayloadOperationActuatorParam0) {
        }

        public Builder setSubActuatorIndex(int v) {
            this.subActuatorIndex = v;
            return this;
        }
    }

    private final int actuatorIndex;
    private final ActionActuatorType actuatorType;
    private final WaypointAircraftControlParam aircraftControlActuatorParam;
    private final WaypointCameraActuatorParam cameraActuatorParam;
    private final WaypointGimbalActuatorParam gimbalActuatorParam;
    private final WaypointNavigationActionParam navigationActionParam;
    private final WaypointPayloadOperationActuatorParam payloadActuatorParam;
    private final int subActuatorIndex;

    public WaypointActuator(Builder waypointActuator$Builder0) {
        this.actuatorType = Builder.access$000(waypointActuator$Builder0);
        this.actuatorIndex = waypointActuator$Builder0.actuatorIndex;
        this.subActuatorIndex = Builder.access$200(waypointActuator$Builder0);
        this.cameraActuatorParam = Builder.access$300(waypointActuator$Builder0);
        this.gimbalActuatorParam = Builder.access$400(waypointActuator$Builder0);
        this.aircraftControlActuatorParam = Builder.access$500(waypointActuator$Builder0);
        this.payloadActuatorParam = Builder.access$600(waypointActuator$Builder0);
        this.navigationActionParam = Builder.access$700(waypointActuator$Builder0);
    }

    public int getActuatorIndex() {
    }

    public ActionActuatorType getActuatorType() {
        return this.actuatorType;
    }

    public WaypointAircraftControlParam getAircraftControlActuatorParam() {
        return this.aircraftControlActuatorParam;
    }

    public WaypointCameraActuatorParam getCameraActuatorParam() {
    }

    public WaypointGimbalActuatorParam getGimbalActuatorParam() {
    }

    public WaypointNavigationActionParam getNavigationActionParam() {
    }

    public WaypointPayloadOperationActuatorParam getPayloadActuatorParam() {
    }

    public int getSubActuatorIndex() {
    }

    @Override
    public String toString() {
    }
}

