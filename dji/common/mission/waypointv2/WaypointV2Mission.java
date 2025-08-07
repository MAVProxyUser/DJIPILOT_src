package dji.common.mission.waypointv2;

import dji.common.error.DJIError;
import dji.common.model.LocationCoordinate2D;
import java.util.List;

public class WaypointV2Mission {
    public static class Builder {
        private float autoFlightSpeed;
        private boolean exitMissionOnRCSignalLostEnabled;
        private MissionFinishedAction finishedAction;
        private MissionGotoWaypointMode gotoFirstWaypointMode;
        private float maxFlightSpeed;
        private long missionID;
        private LocationCoordinate2D pointOfInterest;
        private int repeatTimes;
        protected int waypointCount;
        private List waypointList;

        static long access$000(Builder waypointV2Mission$Builder0) {
        }

        static float access$100(Builder waypointV2Mission$Builder0) {
        }

        static float access$200(Builder waypointV2Mission$Builder0) {
        }

        static MissionFinishedAction access$300(Builder waypointV2Mission$Builder0) {
            return waypointV2Mission$Builder0.finishedAction;
        }

        static MissionGotoWaypointMode access$400(Builder waypointV2Mission$Builder0) {
        }

        static boolean access$500(Builder waypointV2Mission$Builder0) {
            return waypointV2Mission$Builder0.exitMissionOnRCSignalLostEnabled;
        }

        static LocationCoordinate2D access$600(Builder waypointV2Mission$Builder0) {
        }

        static int access$700(Builder waypointV2Mission$Builder0) {
        }

        static List access$800(Builder waypointV2Mission$Builder0) {
        }

        public Builder addWaypoint(WaypointV2 waypointV20) {
        }

        public Builder addwaypoints(List list0) {
            this.waypointList.addAll(list0);
            this.waypointCount += list0.size();
            return this;
        }

        public WaypointV2Mission build() {
            return new WaypointV2Mission(this);
        }

        public float getAutoFlightSpeed() {
        }

        public MissionFinishedAction getFinishedAction() {
            return this.finishedAction;
        }

        public MissionGotoWaypointMode getGotoFirstWaypointMode() {
        }

        public float getMaxFlightSpeed() {
        }

        public long getMissionID() {
        }

        public LocationCoordinate2D getPointOfInterest() {
            return this.pointOfInterest;
        }

        public int getRepeatTimes() {
            return this.repeatTimes;
        }

        public int getWaypointCount() {
        }

        public List getWaypointList() {
            return this.waypointList;
        }

        public boolean isExitMissionOnRCSignalLostEnabled() {
        }

        public Builder removeWaypoint(int v) {
        }

        public Builder removeWaypoint(WaypointV2 waypointV20) {
        }

        public Builder setAutoFlightSpeed(float f) {
        }

        public Builder setExitMissionOnRCSignalLostEnabled(boolean z) {
            this.exitMissionOnRCSignalLostEnabled = z;
            return this;
        }

        public Builder setFinishedAction(MissionFinishedAction waypointV2MissionTypes$MissionFinishedAction0) {
        }

        public Builder setGotoFirstWaypointMode(MissionGotoWaypointMode waypointV2MissionTypes$MissionGotoWaypointMode0) {
        }

        public Builder setMaxFlightSpeed(float f) {
        }

        public Builder setMissionID(long v) {
        }

        public Builder setPointOfInterest(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder setRepeatTimes(int v) {
        }
    }

    private final float autoFlightSpeed;
    private final boolean exitMissionOnRCSignalLostEnabled;
    private final MissionFinishedAction finishedAction;
    private final MissionGotoWaypointMode gotoFirstWaypointMode;
    private final float maxFlightSpeed;
    private final long missionID;
    private final LocationCoordinate2D pointOfInterest;
    private final int repeatTimes;
    private final int waypointCount;
    private final List waypointList;

    public WaypointV2Mission(Builder waypointV2Mission$Builder0) {
    }

    public DJIError checkParameters() {
    }

    public float getAutoFlightSpeed() {
    }

    public MissionFinishedAction getFinishedAction() {
    }

    public MissionGotoWaypointMode getGotoFirstWaypointMode() {
        return this.gotoFirstWaypointMode;
    }

    public float getMaxFlightSpeed() {
        return this.maxFlightSpeed;
    }

    public long getMissionID() {
    }

    public LocationCoordinate2D getPointOfInterest() {
    }

    public int getRepeatTimes() {
    }

    public WaypointV2 getWaypointAtIndex(int v) {
    }

    public int getWaypointCount() {
        return this.waypointCount;
    }

    public List getWaypointList() {
    }

    public boolean isComplete() {
    }

    public boolean isExitMissionOnRCSignalLostEnabled() {
    }

    @Override
    public String toString() {
        return "WaypointV2Mission{waypointCount=" + this.waypointCount + ", missionID=" + this.missionID + ", maxFlightSpeed=" + this.maxFlightSpeed + ", autoFlightSpeed=" + this.autoFlightSpeed + ", finishedAction=" + this.finishedAction + ", gotoFirstWaypointMode=" + this.gotoFirstWaypointMode + ", exitMissionOnRCSignalLostEnabled=" + this.exitMissionOnRCSignalLostEnabled + ", pointOfInterest=" + this.pointOfInterest + ", repeatTimes=" + this.repeatTimes + ", waypointList=" + this.waypointList + '}';
    }
}

