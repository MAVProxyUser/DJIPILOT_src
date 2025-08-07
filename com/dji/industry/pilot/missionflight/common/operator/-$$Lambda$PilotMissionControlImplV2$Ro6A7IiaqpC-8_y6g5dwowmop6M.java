package com.dji.industry.pilot.missionflight.common.operator;

import dji.common.error.DJIError;
import dji.common.error.DJIWaypointV2Error;
import dji.common.util.CommonCallbacks.CompletionCallback;
import io.reactivex.CompletableEmitter;

public final class -..Lambda.PilotMissionControlImplV2.Ro6A7IiaqpC-8_y6g5dwowmop6M implements CompletionCallback {
    private final CompletableEmitter f$0;

    public -..Lambda.PilotMissionControlImplV2.Ro6A7IiaqpC-8_y6g5dwowmop6M(CompletableEmitter completableEmitter0) {
        this.f$0 = completableEmitter0;
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.f$0, ((DJIWaypointV2Error)dJIError0));
    }
}

