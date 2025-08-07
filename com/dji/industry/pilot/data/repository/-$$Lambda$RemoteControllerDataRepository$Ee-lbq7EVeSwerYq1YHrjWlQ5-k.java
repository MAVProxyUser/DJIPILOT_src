package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.domain.model.SecondaryDisplayMode;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

public final class -..Lambda.RemoteControllerDataRepository.Ee-lbq7EVeSwerYq1YHrjWlQ5-k implements ObservableOnSubscribe {
    private final RemoteControllerDataRepository f$0;
    private final SecondaryDisplayMode f$1;

    public -..Lambda.RemoteControllerDataRepository.Ee-lbq7EVeSwerYq1YHrjWlQ5-k(RemoteControllerDataRepository remoteControllerDataRepository0, SecondaryDisplayMode secondaryDisplayMode0) {
        this.f$0 = remoteControllerDataRepository0;
        this.f$1 = secondaryDisplayMode0;
    }

    @Override  // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter0) {
        RemoteControllerDataRepository.lambda$Ee-lbq7EVeSwerYq1YHrjWlQ5-k(this.f$0, this.f$1, observableEmitter0);
    }
}

