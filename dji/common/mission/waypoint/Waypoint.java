package dji.common.mission.waypoint;

import dji.common.error.DJIError;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.LocationUtils;
import java.util.List;

public class Waypoint {
    public static final int MAX_ACTION_COUNT;
    public static final int MAX_ACTION_REPEAT_TIMES;
    public static final int MAX_ACTION_TIMEOUT;
    public static final float MAX_ALTITUDE;
    public static final float MAX_CORNER_RADIUS;
    public static final float MAX_GIMBAL_PITCH;
    public static final int MAX_HEADING;
    public static final float MAX_SPEED;
    public static final int MIN_ACTION_REPEAT_TIMES;
    public static final int MIN_ACTION_TIMEOUT;
    public static final float MIN_ALTITUDE;
    public static final float MIN_CORNER_RADIUS;
    public static final float MIN_GIMBAL_PITCH;
    public static final int MIN_HEADING;
    public static final float MIN_SPEED;
    public int actionRepeatTimes;
    public int actionTimeoutInSeconds;
    public float altitude;
    public LocationCoordinate2D coordinate;
    public float cornerRadiusInMeters;
    public float gimbalPitch;
    public int heading;
    public boolean isUseCustomDirection;
    public float shootPhotoDistanceInterval;
    public float shootPhotoTimeInterval;
    public float speed;
    public WaypointTurnMode turnMode;
    public List waypointActions;

    public Waypoint() {
    }

    public Waypoint(double f, double f1, float f2) {
    }

    public boolean addAction(WaypointAction waypointAction0) {
    }

    public boolean adjustActionAtIndex(int v, WaypointAction waypointAction0) {
    }

    public DJIError checkParameters() {
    }

    public WaypointAction getActionAtIndex(int v) {
    }

    public int getHeadingInner() {
    }

    public boolean insertAction(WaypointAction waypointAction0, int v) {
    }

    public boolean isEqualPosition(Waypoint waypoint0) {
        return ((LocationUtils.getDistanceInMeterFromTwoGPSLocations(this.coordinate.getLatitude(), this.coordinate.getLongitude(), waypoint0.coordinate.getLatitude(), waypoint0.coordinate.getLongitude()) < 0.5)) && ((((double)Math.abs(this.altitude - waypoint0.altitude)) < 0.5));
    }

    public boolean removeAction(WaypointAction waypointAction0) {
    }

    public boolean removeActionAtIndex(int v) {
    }

    public void removeAllAction() {
    }

    public void setHeadingInner(int v) {
    }

    @Override
    public String toString() {
    }
}

