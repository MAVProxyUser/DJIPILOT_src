package com.dji.industry.pilot.playback.data.model;

import com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;

public final class -..Lambda.DroneMedia.cGf6rdHDgYzgzvhZaM9hzXMnu_k implements CompletionCallback {
    private final DroneMedia f$0;
    private final WeakObservableEmitter f$1;
    private final FetchCompleteCallback f$2;

    public -..Lambda.DroneMedia.cGf6rdHDgYzgzvhZaM9hzXMnu_k(DroneMedia droneMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
        this.f$0 = droneMedia0;
        this.f$1 = weakObservableEmitter0;
        this.f$2 = fetchCompleteCallback0;
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        DroneMedia.lambda$cGf6rdHDgYzgzvhZaM9hzXMnu_k(this.f$0, this.f$1, this.f$2, dJIError0);
    }
}

