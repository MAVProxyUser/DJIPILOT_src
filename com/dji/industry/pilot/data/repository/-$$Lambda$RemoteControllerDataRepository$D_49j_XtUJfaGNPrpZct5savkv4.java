package com.dji.industry.pilot.data.repository;

import dji.common.remotecontroller.HardwareState.HardwareStateCallback;
import dji.common.remotecontroller.HardwareState;
import dji.sdk.remotecontroller.RemoteController;
import io.reactivex.ObservableEmitter;

public final class -..Lambda.RemoteControllerDataRepository.D_49j_XtUJfaGNPrpZct5savkv4 implements HardwareStateCallback {
    private final ObservableEmitter f$0;
    private final RemoteController f$1;

    public -..Lambda.RemoteControllerDataRepository.D_49j_XtUJfaGNPrpZct5savkv4(ObservableEmitter observableEmitter0, RemoteController remoteController0) {
    }

    @Override  // dji.common.remotecontroller.HardwareState$HardwareStateCallback
    public final void onUpdate(HardwareState hardwareState0) {
        RemoteControllerDataRepository.lambda$D_49j_XtUJfaGNPrpZct5savkv4(this.f$0, this.f$1, hardwareState0);
    }
}

