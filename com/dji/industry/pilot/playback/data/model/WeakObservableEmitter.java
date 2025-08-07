package com.dji.industry.pilot.playback.data.model;

import io.reactivex.Emitter;
import java.lang.ref.WeakReference;

public class WeakObservableEmitter implements Emitter {
    private WeakReference gfk;

    public WeakObservableEmitter(Emitter emitter0) {
    }

    @Override  // io.reactivex.Emitter
    public void onComplete() {
    }

    @Override  // io.reactivex.Emitter
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Emitter
    public void onNext(Object object0) {
    }
}

