package com.dji.industry.pilot.data.repository.impl;

import dji.common.flightcontroller.RTKState.Callback;
import dji.common.flightcontroller.RTKState;
import io.reactivex.ObservableEmitter;

public final class -..Lambda.rBum80PcDM7NrkwE1se07KaCM1A implements Callback {
    private final ObservableEmitter f$0;

    public -..Lambda.rBum80PcDM7NrkwE1se07KaCM1A(ObservableEmitter observableEmitter0) {
    }

    @Override  // dji.common.flightcontroller.RTKState$Callback
    public final void onUpdate(RTKState rTKState0) {
        this.f$0.onNext(rTKState0);
    }
}

