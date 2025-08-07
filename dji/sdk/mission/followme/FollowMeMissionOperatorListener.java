package dji.sdk.mission.followme;

import dji.common.error.DJIError;
import dji.common.mission.followme.FollowMeMissionEvent;

public interface FollowMeMissionOperatorListener {
    void onExecutionFinish(DJIError arg1);

    void onExecutionStart();

    void onExecutionUpdate(FollowMeMissionEvent arg1);
}

