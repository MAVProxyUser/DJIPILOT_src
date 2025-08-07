package dji.common.mission.waypointv2;

import dji.common.model.LocationCoordinate2D;

public class WaypointV2 {
    public static final class Builder {
        private double altitude;
        private float autoFlightSpeed;
        private LocationCoordinate2D coordinate;
        private float dampingDistance;
        private WaypointV2FlightPathMode flightPathMode;
        private float heading;
        private WaypointV2HeadingMode headingMode;
        private float maxFlightSpeed;
        private LocationCoordinate2D pointOfInterest;
        private double pointOfInterestAltitude;
        private WaypointV2TurnMode turnMode;
        private boolean usingWaypointAutoFlightSpeed;
        private boolean usingWaypointMaxFlightSpeed;

        static LocationCoordinate2D access$000(Builder waypointV2$Builder0) {
        }

        static double access$100(Builder waypointV2$Builder0) {
        }

        static float access$1000(Builder waypointV2$Builder0) {
        }

        static float access$1100(Builder waypointV2$Builder0) {
        }

        static float access$1200(Builder waypointV2$Builder0) {
        }

        static LocationCoordinate2D access$200(Builder waypointV2$Builder0) {
            return waypointV2$Builder0.pointOfInterest;
        }

        static double access$300(Builder waypointV2$Builder0) {
            return waypointV2$Builder0.pointOfInterestAltitude;
        }

        static WaypointV2FlightPathMode access$400(Builder waypointV2$Builder0) {
        }

        static WaypointV2HeadingMode access$500(Builder waypointV2$Builder0) {
        }

        static float access$600(Builder waypointV2$Builder0) {
        }

        static WaypointV2TurnMode access$700(Builder waypointV2$Builder0) {
        }

        static boolean access$800(Builder waypointV2$Builder0) {
        }

        static boolean access$900(Builder waypointV2$Builder0) {
        }

        public WaypointV2 build() {
        }

        public Builder setAltitude(double f) {
        }

        public Builder setAutoFlightSpeed(float f) {
        }

        public Builder setCoordinate(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder setDampingDistance(float f) {
        }

        public Builder setFlightPathMode(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
        }

        public Builder setHeading(float f) {
            this.heading = f;
            return this;
        }

        public Builder setHeadingMode(WaypointV2HeadingMode waypointV2MissionTypes$WaypointV2HeadingMode0) {
        }

        public Builder setMaxFlightSpeed(float f) {
        }

        public Builder setPointOfInterest(LocationCoordinate2D locationCoordinate2D0) {
            this.pointOfInterest = locationCoordinate2D0;
            return this;
        }

        public Builder setPointOfInterestAltitude(float f) {
            this.pointOfInterestAltitude = (double)f;
            return this;
        }

        public Builder setTurnMode(WaypointV2TurnMode waypointV2MissionTypes$WaypointV2TurnMode0) {
        }

        public Builder setUsingWaypointAutoFlightSpeed(boolean z) {
        }

        public Builder setUsingWaypointMaxFlightSpeed(boolean z) {
        }
    }

    private final double altitude;
    private final float autoFlightSpeed;
    private final LocationCoordinate2D coordinate;
    private final float dampingDistance;
    private final WaypointV2FlightPathMode flightPathMode;
    private final float heading;
    private final WaypointV2HeadingMode headingMode;
    private final float maxFlightSpeed;
    private final LocationCoordinate2D pointOfInterest;
    private final double pointOfInterestAltitude;
    private final WaypointV2TurnMode turnMode;
    private final boolean usingWaypointAutoFlightSpeed;
    private final boolean usingWaypointMaxFlightSpeed;

    private WaypointV2(Builder waypointV2$Builder0) {
    }

    WaypointV2(Builder waypointV2$Builder0, dji.common.mission.waypointv2.WaypointV2.1 waypointV2$10) {
    }

    public double getAltitude() {
    }

    public float getAutoFlightSpeed() {
    }

    public LocationCoordinate2D getCoordinate() {
    }

    public float getDampingDistance() {
    }

    public WaypointV2FlightPathMode getFlightPathMode() {
    }

    public float getHeading() {
        return this.heading;
    }

    public WaypointV2HeadingMode getHeadingMode() {
    }

    public float getMaxFlightSpeed() {
    }

    public LocationCoordinate2D getPointOfInterest() {
    }

    public double getPointOfInterestAltitude() {
    }

    public WaypointV2TurnMode getTurnMode() {
    }

    public boolean isUsingWaypointAutoFlightSpeed() {
    }

    public boolean isUsingWaypointMaxFlightSpeed() {
    }

    @Override
    public String toString() {
    }

    class dji.common.mission.waypointv2.WaypointV2.1 {
    }

}

