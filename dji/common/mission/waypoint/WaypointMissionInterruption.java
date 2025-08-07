package dji.common.mission.waypoint;

import dji.common.model.LocationCoordinate2D;

public class WaypointMissionInterruption {
    public static final class Builder {
        private float altitude;
        private LocationCoordinate2D coordinate;
        private int index;
        private int missionID;

        private Builder() {
        }

        Builder(dji.common.mission.waypoint.WaypointMissionInterruption.1 waypointMissionInterruption$10) {
        }

        static LocationCoordinate2D access$000(Builder waypointMissionInterruption$Builder0) {
        }

        static int access$100(Builder waypointMissionInterruption$Builder0) {
        }

        static float access$200(Builder waypointMissionInterruption$Builder0) {
        }

        static int access$300(Builder waypointMissionInterruption$Builder0) {
            return waypointMissionInterruption$Builder0.missionID;
        }

        public Builder altitude(float f) {
        }

        public WaypointMissionInterruption build() {
        }

        public Builder coordinate(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder index(int v) {
        }

        public Builder missionID(int v) {
        }
    }

    private float altitude;
    private LocationCoordinate2D coordinate;
    private int index;
    private int missionID;

    private WaypointMissionInterruption(Builder waypointMissionInterruption$Builder0) {
    }

    WaypointMissionInterruption(Builder waypointMissionInterruption$Builder0, dji.common.mission.waypoint.WaypointMissionInterruption.1 waypointMissionInterruption$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAltitude() {
        return this.altitude;
    }

    public LocationCoordinate2D getCoordinate() {
    }

    public int getIndex() {
        return this.index;
    }

    public int getMissionID() {
        return this.missionID;
    }

    @Override
    public int hashCode() {
    }

    public static Builder newBuilder() {
    }

    @Override
    public String toString() {
        return "WaypointMissionInterruption{coordinate=" + this.coordinate + ", index=" + this.index + ", altitude=" + this.altitude + ", missionID=" + this.missionID + '}';
    }

    class dji.common.mission.waypoint.WaypointMissionInterruption.1 {
    }

}

