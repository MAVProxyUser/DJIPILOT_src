package dji.common.mission.followme;

import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;

public class FollowMeExecutionData {
    private float distance;
    private FollowMeMissionExecuteState executeState;
    private int gpsRate;

    public FollowMeExecutionData(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
        this.executeState = FollowMeMissionExecuteState.find(dataFlycGetPushWayPointMissionInfo0.getFollowMeStatus());
        this.distance = ((float)dataFlycGetPushWayPointMissionInfo0.getFollowMeDistance()) / 100.0f;
        this.gpsRate = dataFlycGetPushWayPointMissionInfo0.getFollowMeGpsLevel();
    }

    @Override
    public boolean equals(Object object0) {
    }

    public FollowMeMissionExecuteState getExecutionState() {
        return this.executeState;
    }

    public int getGpsRate() {
    }

    public float getHorizontalDistance() {
    }

    @Override
    public int hashCode() {
        return (this.executeState.hashCode() * 0x1F + this.gpsRate) * 0x1F + Float.floatToIntBits(this.distance);
    }
}

