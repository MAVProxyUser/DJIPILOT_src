package dji.sdk.mission.waypoint;

import dji.common.mission.waypointv2.Action.ActionState;
import dji.common.mission.waypointv2.Action.InterruptRecoverActionType;
import dji.common.mission.waypointv2.WaypointV2Mission;
import dji.common.mission.waypointv2.WaypointV2MissionState;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayTeachMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import java.util.List;

public interface WaypointV2MissionOperator {
    void addActionListener(WaypointV2ActionListener arg1);

    void addNewActionUnderTrajectoryReplayTeachMode(TrajectoryReplayTeachMode arg1, CompletionCallback arg2);

    void addNewWaypointUnderTrajectoryReplayTeachMode(TrajectoryReplayTeachMode arg1, CompletionCallback arg2);

    void addTrajectoryReplayStateListener(WaypointV2TrajectoryReplayStateListener arg1);

    void addWaypointEventListener(WaypointV2MissionOperatorListener arg1);

    void cancelTrajectoryReplayTeachMode(CompletionCallback arg1);

    void cancelUploadingMission(CompletionCallback arg1);

    void cancelV2UploadAction(CompletionCallback arg1);

    void downloadActions(CompletionCallback arg1);

    void downloadMission(CompletionCallback arg1);

    void enterTrajectoryReplayTeachMode(long arg1, CompletionCallback arg2);

    void exitTrajectoryReplayTeachMode(CompletionCallbackWithTwoParam arg1);

    void getAutoFlightSpeed(CompletionCallbackWith arg1);

    ActionState getCurrentActionState();

    WaypointV2MissionState getCurrentState();

    int getLoadedActionCount();

    List getLoadedActions();

    WaypointV2Mission getLoadedMission();

    void getTrajectoryReplayTeachMissionAndActions(CompletionCallbackWithTwoParam arg1);

    void getWaypoint2SuspendType(CompletionCallbackWith arg1);

    void interruptMission(CompletionCallback arg1);

    void loadMission(WaypointV2Mission arg1, CompletionCallback arg2);

    void recoverMission(InterruptRecoverActionType arg1, CompletionCallback arg2);

    void recoverMission(CompletionCallback arg1);

    void removeActionListener(WaypointV2ActionListener arg1);

    void removeLastTrajectoryReplayTeachActions(CompletionCallback arg1);

    void removeLastTrajectoryReplayTeachMissionAndActions(CompletionCallback arg1);

    void removeTrajectoryReplayStateChangeListener(WaypointV2TrajectoryReplayStateListener arg1);

    void removeWaypointListener(WaypointV2MissionOperatorListener arg1);

    void setActionMediaFilePath(String arg1);

    void setAutoFlightSpeed(float arg1, CompletionCallback arg2);

    void startMission(CompletionCallback arg1);

    void stopMission(CompletionCallback arg1);

    void uploadMission(CompletionCallback arg1);

    void uploadWaypointActions(List arg1, CompletionCallback arg2);
}

