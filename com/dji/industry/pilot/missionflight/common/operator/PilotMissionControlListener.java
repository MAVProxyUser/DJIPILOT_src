package com.dji.industry.pilot.missionflight.common.operator;

import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.PilotVoiceNotifyType;
import dji.common.error.DJIError;

public interface PilotMissionControlListener {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionEvent arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionUploadEvent arg1);

    void onExecutionFinish(DJIError arg1);

    void onExecutionStart();
}

