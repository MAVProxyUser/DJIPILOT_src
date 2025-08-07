package dji.sdk.mission.waypoint;

import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayStateChangeInformation;

public interface WaypointV2TrajectoryReplayStateListener {
    void onStateChange(TrajectoryReplayStateChangeInformation arg1);
}

