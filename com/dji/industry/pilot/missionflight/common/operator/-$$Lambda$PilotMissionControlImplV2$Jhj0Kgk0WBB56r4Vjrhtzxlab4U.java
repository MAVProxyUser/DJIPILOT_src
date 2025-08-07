package com.dji.industry.pilot.missionflight.common.operator;

import dji.common.error.DJIError;
import dji.common.error.DJIWaypointV2Error;
import dji.common.util.CommonCallbacks.CompletionCallback;
import io.reactivex.CompletableEmitter;

public final class -..Lambda.PilotMissionControlImplV2.Jhj0Kgk0WBB56r4Vjrhtzxlab4U implements CompletionCallback {
    private final CompletableEmitter f$0;

    public -..Lambda.PilotMissionControlImplV2.Jhj0Kgk0WBB56r4Vjrhtzxlab4U(CompletableEmitter completableEmitter0) {
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        PilotMissionControlImplV2.lambda$Jhj0Kgk0WBB56r4Vjrhtzxlab4U(this.f$0, ((DJIWaypointV2Error)dJIError0));
    }
}

