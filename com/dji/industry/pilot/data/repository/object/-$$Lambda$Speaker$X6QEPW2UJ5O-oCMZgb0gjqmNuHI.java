package com.dji.industry.pilot.data.repository.object;

import dji.sdk.media.AudioMediaFile;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

public final class -..Lambda.Speaker.X6QEPW2UJ5O-oCMZgb0gjqmNuHI implements ObservableOnSubscribe {
    private final Speaker f$0;
    private final AudioMediaFile f$1;

    public -..Lambda.Speaker.X6QEPW2UJ5O-oCMZgb0gjqmNuHI(Speaker speaker0, AudioMediaFile audioMediaFile0) {
        this.f$0 = speaker0;
        this.f$1 = audioMediaFile0;
    }

    @Override  // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter0) {
        Speaker.lambda$X6QEPW2UJ5O-oCMZgb0gjqmNuHI(this.f$0, this.f$1, observableEmitter0);
    }
}

