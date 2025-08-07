package dji.sdk.mission.waypoint;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.WaypointV2MissionDownloadEvent;
import dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent;
import dji.common.mission.waypointv2.WaypointV2MissionUploadEvent;

public interface WaypointV2MissionOperatorListener {
    void onDownloadUpdate(WaypointV2MissionDownloadEvent arg1);

    void onExecutionFinish(DJIWaypointV2Error arg1);

    void onExecutionStart();

    void onExecutionStopped();

    void onExecutionUpdate(WaypointV2MissionExecutionEvent arg1);

    void onUploadUpdate(WaypointV2MissionUploadEvent arg1);
}

