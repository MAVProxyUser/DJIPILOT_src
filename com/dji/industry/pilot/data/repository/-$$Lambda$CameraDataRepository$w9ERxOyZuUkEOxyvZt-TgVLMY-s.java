package com.dji.industry.pilot.data.repository;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import io.reactivex.ObservableEmitter;

public final class -..Lambda.CameraDataRepository.w9ERxOyZuUkEOxyvZt-TgVLMY-s implements CompletionCallback {
    private final ObservableEmitter f$0;

    public -..Lambda.CameraDataRepository.w9ERxOyZuUkEOxyvZt-TgVLMY-s(ObservableEmitter observableEmitter0) {
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        CameraDataRepository.lambda$w9ERxOyZuUkEOxyvZt-TgVLMY-s(this.f$0, dJIError0);
    }
}

