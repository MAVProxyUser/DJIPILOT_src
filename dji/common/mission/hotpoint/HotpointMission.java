package dji.common.mission.hotpoint;

import dji.common.error.DJIError;
import dji.common.model.LocationCoordinate2D;

public class HotpointMission {
    public static final double MAX_ALTITUDE;
    public static final double MAX_RADIUS;
    public static final double MIN_ALTITUDE;
    public static final double MIN_RADIUS;
    private double altitude;
    private float angularVelocity;
    private HotpointHeading heading;
    private LocationCoordinate2D hotpoint;
    private boolean isClockwise;
    private double radius;
    private HotpointStartPoint startPoint;

    public HotpointMission() {
    }

    public HotpointMission(LocationCoordinate2D locationCoordinate2D0, double f, double f1, float f2, boolean z, HotpointStartPoint hotpointStartPoint0, HotpointHeading hotpointHeading0) {
    }

    public DJIError checkParameters() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public double getAltitude() {
    }

    public float getAngularVelocity() {
    }

    public HotpointHeading getHeading() {
    }

    public LocationCoordinate2D getHotpoint() {
    }

    public double getRadius() {
    }

    public HotpointStartPoint getStartPoint() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isClockwise() {
        return this.isClockwise;
    }

    public void resetMissionWithData(HotpointMission hotpointMission0) {
        this.hotpoint = hotpointMission0.hotpoint;
        this.altitude = hotpointMission0.altitude;
        this.radius = hotpointMission0.radius;
        this.angularVelocity = hotpointMission0.angularVelocity;
        this.isClockwise = hotpointMission0.isClockwise;
        this.startPoint = hotpointMission0.startPoint;
        this.heading = hotpointMission0.heading;
    }

    public void setAltitude(double f) {
    }

    public void setAngularVelocity(float f) {
    }

    public void setClockwise(boolean z) {
    }

    public void setHeading(HotpointHeading hotpointHeading0) {
        this.heading = hotpointHeading0;
    }

    public void setHotpoint(LocationCoordinate2D locationCoordinate2D0) {
    }

    public void setRadius(double f) {
    }

    public void setStartPoint(HotpointStartPoint hotpointStartPoint0) {
    }
}

