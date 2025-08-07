package dji.sdk.mission.hotpoint;

import dji.common.error.DJIError;
import dji.common.mission.hotpoint.HotpointMissionEvent;

public interface HotpointMissionOperatorListener {
    void onExecutionFinish(DJIError arg1);

    void onExecutionStart();

    void onExecutionUpdate(HotpointMissionEvent arg1);
}

