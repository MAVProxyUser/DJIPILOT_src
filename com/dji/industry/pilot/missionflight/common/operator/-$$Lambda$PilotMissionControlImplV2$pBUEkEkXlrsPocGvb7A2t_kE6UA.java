package com.dji.industry.pilot.missionflight.common.operator;

import dji.common.error.DJIError;
import dji.common.error.DJIWaypointV2Error;
import dji.common.util.CommonCallbacks.CompletionCallback;
import io.reactivex.CompletableEmitter;

public final class -..Lambda.PilotMissionControlImplV2.pBUEkEkXlrsPocGvb7A2t_kE6UA implements CompletionCallback {
    private final PilotMissionControlImplV2 f$0;
    private final CompletableEmitter f$1;

    public -..Lambda.PilotMissionControlImplV2.pBUEkEkXlrsPocGvb7A2t_kE6UA(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        PilotMissionControlImplV2.lambda$pBUEkEkXlrsPocGvb7A2t_kE6UA(this.f$0, this.f$1, ((DJIWaypointV2Error)dJIError0));
    }
}

