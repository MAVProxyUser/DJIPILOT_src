package com.dji.industry.pilot.data.repository.impl;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import io.reactivex.ObservableEmitter;

public final class -..Lambda.FlyZoneDataRepository.kXnkzHwdFxWRpe_4E4v0H1wfbSk implements CompletionCallback {
    private final ObservableEmitter f$0;

    public -..Lambda.FlyZoneDataRepository.kXnkzHwdFxWRpe_4E4v0H1wfbSk(ObservableEmitter observableEmitter0) {
        this.f$0 = observableEmitter0;
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        FlyZoneDataRepository.lambda$kXnkzHwdFxWRpe_4E4v0H1wfbSk(this.f$0, dJIError0);
    }
}

