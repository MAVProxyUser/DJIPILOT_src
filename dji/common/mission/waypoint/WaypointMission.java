package dji.common.mission.waypoint;

import dji.common.error.DJIError;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.LocationUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class WaypointMission {
    public static class Builder {
        protected float autoFlightSpeed;
        protected WaypointMissionFinishedAction finishedAction;
        protected WaypointMissionFlightPathMode flightPathMode;
        protected WaypointMissionGotoWaypointMode gotoFirstWaypointMode;
        protected WaypointMissionHeadingMode headingMode;
        protected boolean isExitMissionOnRCSignalLostEnabled;
        protected boolean isGimbalElevationOptimizeEnabled;
        protected boolean isGimbalPitchRotationEnabled;
        protected boolean isMultiInterestPointMission;
        protected float lastCalculatedTotalDistance;
        protected Float lastCalculatedTotalTime;
        protected float maxFlightSpeed;
        protected int missionID;
        protected LocationCoordinate2D pointOfInterest;
        protected int repeatTimes;
        protected int waypointCount;
        protected List waypointList;

        public Builder() {
            this.isMultiInterestPointMission = false;
            this.headingMode = WaypointMissionHeadingMode.AUTO;
            this.gotoFirstWaypointMode = WaypointMissionGotoWaypointMode.SAFELY;
            this.isExitMissionOnRCSignalLostEnabled = false;
            this.isGimbalPitchRotationEnabled = false;
            this.isGimbalElevationOptimizeEnabled = false;
            this.repeatTimes = 1;
            this.waypointList = new ArrayList();
            this.waypointCount = 0;
        }

        public Builder(WaypointMission waypointMission0) {
        }

        public Builder addWaypoint(Waypoint waypoint0) {
        }

        public Builder autoFlightSpeed(float f) {
            this.autoFlightSpeed = f;
            return this;
        }

        public WaypointMission build() {
        }

        public float calculateTotalDistance() {
            if(this.waypointList != null && this.waypointList.size() > 1) {
                Iterator iterator0 = this.waypointList.iterator();
                float f = 0.0f;
                for(Waypoint waypoint0 = null; iterator0.hasNext(); waypoint0 = waypoint1) {
                    Object object0 = iterator0.next();
                    Waypoint waypoint1 = (Waypoint)object0;
                    f += (waypoint0 == null ? 0.0f : ((float)LocationUtils.gps2m(waypoint0.coordinate, ((double)waypoint0.altitude), waypoint1.coordinate, ((double)waypoint1.altitude))));
                }
                this.lastCalculatedTotalDistance = f;
                return f;
            }
            this.lastCalculatedTotalDistance = 0.0f;
            return 0.0f;
        }

        public Float calculateTotalTime() {
        }

        public DJIError checkParameters() {
        }

        public Builder finishedAction(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
            this.finishedAction = waypointMissionFinishedAction0;
            return this;
        }

        public Builder flightPathMode(WaypointMissionFlightPathMode waypointMissionFlightPathMode0) {
            this.flightPathMode = waypointMissionFlightPathMode0;
            return this;
        }

        public float getAutoFlightSpeed() {
        }

        public WaypointMissionFinishedAction getFinishedAction() {
        }

        public WaypointMissionFlightPathMode getFlightPathMode() {
        }

        public WaypointMissionGotoWaypointMode getGotoFirstWaypointMode() {
        }

        public WaypointMissionHeadingMode getHeadingMode() {
        }

        public float getLastCalculatedTotalDistance() {
        }

        public Float getLastCalculatedTotalTime() {
        }

        public float getMaxFlightSpeed() {
        }

        public int getMissionID() {
        }

        public LocationCoordinate2D getPointOfInterest() {
        }

        public int getRepeatTimes() {
        }

        public int getWaypointCount() {
        }

        public List getWaypointList() {
            return this.waypointList;
        }

        public Builder gotoFirstWaypointMode(WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0) {
        }

        public Builder headingMode(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
        }

        public Builder insertWaypoint(Waypoint waypoint0, int v) {
        }

        public boolean isExitMissionOnRCSignalLostEnabled() {
        }

        public boolean isGimbalElevationOptimizeEnabled() {
        }

        public boolean isGimbalPitchRotationEnabled() {
        }

        public boolean isMissionComplete() {
            return this.waypointCount != 0 && (this.waypointList != null && this.waypointCount == this.waypointList.size());
        }

        public Builder maxFlightSpeed(float f) {
        }

        public Builder removeWaypoint(int v) {
        }

        public Builder removeWaypoint(Waypoint waypoint0) {
        }

        public Builder repeatTimes(int v) {
        }

        public Builder setExitMissionOnRCSignalLostEnabled(boolean z) {
        }

        public Builder setGimbalElevationOptimizeEnabled(boolean z) {
        }

        public Builder setGimbalPitchRotationEnabled(boolean z) {
        }

        public Builder setMissionID(int v) {
            this.missionID = v;
            return this;
        }

        public Builder setPointOfInterest(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder waypointCount(int v) {
            this.waypointCount = v;
            return this;
        }

        @Deprecated
        public Builder waypointList(List list0) {
            this.waypointList = list0;
            return this;
        }
    }

    public static final float ALMOST_ZERO_SPEED;
    public static final float MAX_AUTO_FLIGHT_SPEED;
    public static final float MAX_FLIGHT_SPEED;
    public static final int MAX_REPEAT_TIME;
    public static final int MAX_WAYPOINT_COUNT;
    public static final float MIN_AUTO_FLIGHT_SPEED;
    public static final float MIN_FLIGHT_SPEED;
    public static final int MIN_REPEAT_TIME;
    public static final int MIN_WAYPOINT_COUNT;
    private final float autoFlightSpeed;
    private final WaypointMissionFinishedAction finishedAction;
    private final WaypointMissionFlightPathMode flightPathMode;
    private final WaypointMissionGotoWaypointMode gotoFirstWaypointMode;
    private final WaypointMissionHeadingMode headingMode;
    private final boolean isExitMissionOnRCSignalLostEnabled;
    private final boolean isGimbalElevationOptimizeEnabled;
    private final boolean isGimbalPitchRotationEnabled;
    private final float maxFlightSpeed;
    private int missionID;
    private final LocationCoordinate2D pointOfInterest;
    private final int repeatTimes;
    private int waypointCount;
    private final List waypointList;

    public WaypointMission(Builder waypointMission$Builder0) {
    }

    static int access$000(WaypointMission waypointMission0) {
    }

    static int access$100(WaypointMission waypointMission0) {
    }

    static boolean access$1000(WaypointMission waypointMission0) {
        return waypointMission0.isGimbalPitchRotationEnabled;
    }

    static boolean access$1100(WaypointMission waypointMission0) {
    }

    static int access$1200(WaypointMission waypointMission0) {
    }

    static List access$1300(WaypointMission waypointMission0) {
    }

    static float access$200(WaypointMission waypointMission0) {
        return waypointMission0.maxFlightSpeed;
    }

    static float access$300(WaypointMission waypointMission0) {
    }

    static WaypointMissionFinishedAction access$400(WaypointMission waypointMission0) {
    }

    static WaypointMissionHeadingMode access$500(WaypointMission waypointMission0) {
        return waypointMission0.headingMode;
    }

    static WaypointMissionFlightPathMode access$600(WaypointMission waypointMission0) {
    }

    static WaypointMissionGotoWaypointMode access$700(WaypointMission waypointMission0) {
    }

    static boolean access$800(WaypointMission waypointMission0) {
        return waypointMission0.isExitMissionOnRCSignalLostEnabled;
    }

    static LocationCoordinate2D access$900(WaypointMission waypointMission0) {
    }

    public DJIError checkParameters() {
    }

    public float getAutoFlightSpeed() {
    }

    public WaypointMissionFinishedAction getFinishedAction() {
        return this.finishedAction;
    }

    public WaypointMissionFlightPathMode getFlightPathMode() {
    }

    public WaypointMissionGotoWaypointMode getGotoFirstWaypointMode() {
        return this.gotoFirstWaypointMode;
    }

    public WaypointMissionHeadingMode getHeadingMode() {
    }

    public float getMaxFlightSpeed() {
    }

    public int getMissionID() {
    }

    public LocationCoordinate2D getPointOfInterest() {
    }

    public int getRepeatTimes() {
    }

    public int getWaypointCount() {
    }

    public List getWaypointList() {
    }

    public boolean isExitMissionOnRCSignalLostEnabled() {
    }

    public boolean isGimbalElevationOptimizeEnabled() {
    }

    public boolean isGimbalPitchRotationEnabled() {
        return this.isGimbalPitchRotationEnabled;
    }
}

