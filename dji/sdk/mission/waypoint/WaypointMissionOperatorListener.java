package dji.sdk.mission.waypoint;

import dji.common.error.DJIError;
import dji.common.mission.waypoint.WaypointMissionDownloadEvent;
import dji.common.mission.waypoint.WaypointMissionExecutionEvent;
import dji.common.mission.waypoint.WaypointMissionUploadEvent;

public interface WaypointMissionOperatorListener {
    void onDownloadUpdate(WaypointMissionDownloadEvent arg1);

    void onExecutionFinish(DJIError arg1);

    void onExecutionStart();

    void onExecutionUpdate(WaypointMissionExecutionEvent arg1);

    void onUploadUpdate(WaypointMissionUploadEvent arg1);
}

