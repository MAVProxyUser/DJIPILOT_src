package dji.common.mission.waypointv2;

public interface WaypointV2ExecutionProgress {
    WaypointV2MissionExecuteState getExecuteState();

    int getTargetWaypointIndex();

    boolean isWaypointReached();
}

