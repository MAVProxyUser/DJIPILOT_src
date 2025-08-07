package dji.sdk.mission.intelligenthotpoint;

import dji.common.error.DJIError;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMissionEvent;

public interface IntelligentHotpointMissionOperatorListener {
    void onExecutionFinish(DJIError arg1);

    void onExecutionStart();

    void onExecutionUpdate(IntelligentHotpointMissionEvent arg1);
}

