package dji.sdk.mission.waypoint;

import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypointv2.Action.ActionDownloadEvent;
import dji.common.mission.waypointv2.Action.ActionExecutionEvent;
import dji.common.mission.waypointv2.Action.ActionUploadEvent;

public interface WaypointV2ActionListener {
    void onDownloadUpdate(ActionDownloadEvent arg1);

    void onExecutionFinish(DJIWaypointV2Error arg1);

    void onExecutionStart();

    void onExecutionUpdate(ActionExecutionEvent arg1);

    void onUploadUpdate(ActionUploadEvent arg1);
}

