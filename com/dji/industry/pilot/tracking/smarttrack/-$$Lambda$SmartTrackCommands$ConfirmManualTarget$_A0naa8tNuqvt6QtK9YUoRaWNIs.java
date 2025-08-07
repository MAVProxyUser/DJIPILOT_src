package com.dji.industry.pilot.tracking.smarttrack;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import io.reactivex.CompletableEmitter;

public final class -..Lambda.SmartTrackCommands.ConfirmManualTarget._A0naa8tNuqvt6QtK9YUoRaWNIs implements CompletionCallback {
    private final CompletableEmitter f$0;

    public -..Lambda.SmartTrackCommands.ConfirmManualTarget._A0naa8tNuqvt6QtK9YUoRaWNIs(CompletableEmitter completableEmitter0) {
        this.f$0 = completableEmitter0;
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        ConfirmManualTarget.lambda$_A0naa8tNuqvt6QtK9YUoRaWNIs(this.f$0, dJIError0);
    }
}

