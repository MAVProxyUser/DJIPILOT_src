package dji.common.mission.waypointv2.Action;

public class WaypointAircraftControlParam {
    public static final class Builder {
        private AircraftControlType aircraftControlType;
        private WaypointAircraftControlStartStopFlyParam flyControlParam;
        private WaypointAircraftControlRotateYawParam rotateYawParam;

        static WaypointAircraftControlRotateYawParam access$000(Builder waypointAircraftControlParam$Builder0) {
        }

        static WaypointAircraftControlStartStopFlyParam access$100(Builder waypointAircraftControlParam$Builder0) {
        }

        static AircraftControlType access$200(Builder waypointAircraftControlParam$Builder0) {
        }

        public WaypointAircraftControlParam build() {
        }

        public Builder setAircraftControlType(AircraftControlType actionTypes$AircraftControlType0) {
        }

        public Builder setFlyControlParam(WaypointAircraftControlStartStopFlyParam waypointAircraftControlStartStopFlyParam0) {
            this.flyControlParam = waypointAircraftControlStartStopFlyParam0;
            return this;
        }

        public Builder setRotateYawParam(WaypointAircraftControlRotateYawParam waypointAircraftControlRotateYawParam0) {
        }
    }

    private final AircraftControlType aircraftControlType;
    private final WaypointAircraftControlStartStopFlyParam flyControlParam;
    private final WaypointAircraftControlRotateYawParam rotateYawParam;

    public WaypointAircraftControlParam(Builder waypointAircraftControlParam$Builder0) {
        this.rotateYawParam = Builder.access$000(waypointAircraftControlParam$Builder0);
        this.flyControlParam = Builder.access$100(waypointAircraftControlParam$Builder0);
        this.aircraftControlType = Builder.access$200(waypointAircraftControlParam$Builder0);
    }

    public AircraftControlType getAircraftControlType() {
        return this.aircraftControlType;
    }

    public WaypointAircraftControlStartStopFlyParam getFlyControlParam() {
    }

    public WaypointAircraftControlRotateYawParam getRotateYawParam() {
    }
}

