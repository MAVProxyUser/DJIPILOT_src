package com.dji.industry.pilot.data.repository;

import dji.common.remotecontroller.RCMode;
import dji.sdk.remotecontroller.RemoteController;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

public final class -..Lambda.RemoteControllerDataRepository.K_YMy4wZIL6UsRqF8NNAvzvUXQc implements ObservableOnSubscribe {
    private final RemoteControllerDataRepository f$0;
    private final RemoteController f$1;
    private final RCMode f$2;

    public -..Lambda.RemoteControllerDataRepository.K_YMy4wZIL6UsRqF8NNAvzvUXQc(RemoteControllerDataRepository remoteControllerDataRepository0, RemoteController remoteController0, RCMode rCMode0) {
        this.f$0 = remoteControllerDataRepository0;
        this.f$1 = remoteController0;
        this.f$2 = rCMode0;
    }

    @Override  // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter0) {
        this.f$0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.f$1, this.f$2, observableEmitter0);
    }
}

