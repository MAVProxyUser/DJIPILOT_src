package com.dji.industry.pilot.data.repository;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import io.reactivex.ObservableEmitter;

public final class -..Lambda.FlightControllerDataRepository.di2LB91BXnmAaHeNA7aZDmGz-xA implements CompletionCallback {
    private final ObservableEmitter f$0;

    public -..Lambda.FlightControllerDataRepository.di2LB91BXnmAaHeNA7aZDmGz-xA(ObservableEmitter observableEmitter0) {
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        FlightControllerDataRepository.lambda$di2LB91BXnmAaHeNA7aZDmGz-xA(this.f$0, dJIError0);
    }
}

