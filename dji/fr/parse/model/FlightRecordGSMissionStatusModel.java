package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo.RunningStatus;

public class FlightRecordGSMissionStatusModel extends DataBase {
    public FlightRecordGSMissionStatusModel(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCurrentHeight() {
    }

    public int getCurrentStatus() {
    }

    public int getErrorNotification() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public int getFollowMeDistance() {
        return (int)(((Integer)this.get(2, 2, Integer.class)));
    }

    public int getFollowMeGpsLevel() {
    }

    public int getFollowMeReason() {
    }

    public int getFollowMeStatus() {
    }

    public int getHotPointMissionStatus() {
    }

    public int getHotPointRadius() {
        return (int)(((Integer)this.get(2, 2, Integer.class)));
    }

    public int getHotPointReason() {
        return (int)(((Integer)this.get(4, 1, Integer.class)));
    }

    public int getHotPointSpeed() {
    }

    public int getLastMissionType() {
    }

    public int getLimitedHeight() {
    }

    public int getMissionStatus() {
    }

    public int getMissionType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int getReserved() {
    }

    public RunningStatus getRunningStatus() {
    }

    public int getTargetWayPoint() {
    }

    public int getWayPointStatus() {
        return (int)(((Integer)this.get(4, 1, Integer.class)));
    }

    public int getWaypointMissionVelocity() {
    }

    public boolean isBroken() {
    }

    public boolean isClockwise() {
        return (((int)(((Integer)this.get(7, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isPositionValid() {
    }

    public int isTrackingEnabled() {
    }

    public boolean isVelocityControl() {
        return this.getMissionType() != 6 || (((int)(((Integer)this.get(2, 1, Integer.class)))) & 2) != 0;
    }
}

