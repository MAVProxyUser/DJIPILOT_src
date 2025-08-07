package dji.common.mission.intelligenthotpoint;

import dji.common.error.DJIError;
import dji.common.model.LocationCoordinate2D;

public class IntelligentHotpointMission {
    public static final double MAX_ALTITUDE;
    public static final double MAX_RADIUS;
    public static final double MIN_ALTITUDE;
    public static final double MIN_RADIUS;
    private float altitude;
    private float angularVelocity;
    private LocationCoordinate2D hotpoint;
    private float radius;

    public IntelligentHotpointMission() {
    }

    public IntelligentHotpointMission(LocationCoordinate2D locationCoordinate2D0) {
    }

    public IntelligentHotpointMission(LocationCoordinate2D locationCoordinate2D0, float f, float f1, float f2) {
    }

    public DJIError checkParameters() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAltitude() {
    }

    public float getAngularVelocity() {
    }

    public LocationCoordinate2D getHotpoint() {
        return this.hotpoint;
    }

    public float getRadius() {
    }

    @Override
    public int hashCode() {
    }

    public void resetMissionWithData(IntelligentHotpointMission intelligentHotpointMission0) {
    }

    public void setAltitude(float f) {
        this.altitude = f;
    }

    public void setAngularVelocity(float f) {
    }

    public void setHotpoint(LocationCoordinate2D locationCoordinate2D0) {
    }

    public void setRadius(float f) {
    }
}

