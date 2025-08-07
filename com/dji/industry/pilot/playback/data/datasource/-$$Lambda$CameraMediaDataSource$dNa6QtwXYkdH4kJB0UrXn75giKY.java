package com.dji.industry.pilot.playback.data.datasource;

import com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback;
import com.dji.industry.pilot.playback.data.model.WeakCompletableEmitter;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;

public final class -..Lambda.CameraMediaDataSource.dNa6QtwXYkdH4kJB0UrXn75giKY implements CompletionCallback {
    private final FetchCompleteCallback f$0;
    private final WeakCompletableEmitter f$1;

    public -..Lambda.CameraMediaDataSource.dNa6QtwXYkdH4kJB0UrXn75giKY(FetchCompleteCallback fetchCompleteCallback0, WeakCompletableEmitter weakCompletableEmitter0) {
        this.f$0 = fetchCompleteCallback0;
        this.f$1 = weakCompletableEmitter0;
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
    }
}

