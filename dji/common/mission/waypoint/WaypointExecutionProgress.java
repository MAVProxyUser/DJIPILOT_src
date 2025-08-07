package dji.common.mission.waypoint;

import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;

public class WaypointExecutionProgress {
    public @interface InitialValue {
    }

    public static final int UNKNOWN;
    public WaypointMissionExecuteState executeState;
    public boolean isWaypointReached;
    public int targetWaypointIndex;
    public int totalWaypointCount;

    public WaypointExecutionProgress() {
    }

    public WaypointExecutionProgress(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
        this.targetWaypointIndex = dataFlycGetPushWayPointMissionInfo0.getTargetWayPoint();
        this.executeState = WaypointMissionExecuteState.find(dataFlycGetPushWayPointMissionInfo0.getCurrentStatus());
        this.executeState = dataFlycGetPushWayPointMissionInfo0.getCurrentStatus() == 7 ? WaypointMissionExecuteState.MOVING : WaypointMissionExecuteState.find(dataFlycGetPushWayPointMissionInfo0.getCurrentStatus());
        switch(this.executeState) {
            case BEGIN_ACTION: 
            case DOING_ACTION: 
            case FINISHED_ACTION: {
                this.isWaypointReached = true;
                this.totalWaypointCount = -1;
                return;
            }
            default: {
                this.isWaypointReached = false;
                this.totalWaypointCount = -1;
                return;
            }
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 == null ? false : ((object0 instanceof WaypointExecutionProgress)) && ((WaypointExecutionProgress)object0).targetWaypointIndex == this.targetWaypointIndex && ((WaypointExecutionProgress)object0).isWaypointReached == this.isWaypointReached && ((WaypointExecutionProgress)object0).executeState == this.executeState && ((WaypointExecutionProgress)object0).totalWaypointCount == this.totalWaypointCount;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

