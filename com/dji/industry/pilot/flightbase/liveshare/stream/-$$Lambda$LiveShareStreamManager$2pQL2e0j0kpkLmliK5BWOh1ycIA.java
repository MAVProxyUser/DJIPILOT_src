package com.dji.industry.pilot.flightbase.liveshare.stream;

import dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

public final class -..Lambda.LiveShareStreamManager.2pQL2e0j0kpkLmliK5BWOh1ycIA implements ObservableOnSubscribe {
    private final LiveShareStreamManager f$0;
    private final SmartTrackPositionInfo f$1;

    public -..Lambda.LiveShareStreamManager.2pQL2e0j0kpkLmliK5BWOh1ycIA(LiveShareStreamManager liveShareStreamManager0, SmartTrackPositionInfo smartTrackPositionInfo0) {
        this.f$0 = liveShareStreamManager0;
        this.f$1 = smartTrackPositionInfo0;
    }

    @Override  // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter0) {
        LiveShareStreamManager.lambda$2pQL2e0j0kpkLmliK5BWOh1ycIA(this.f$0, this.f$1, observableEmitter0);
    }
}

