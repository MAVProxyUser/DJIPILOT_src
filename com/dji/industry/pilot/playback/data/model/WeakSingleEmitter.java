package com.dji.industry.pilot.playback.data.model;

import io.reactivex.SingleEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import java.lang.ref.WeakReference;

public class WeakSingleEmitter implements SingleEmitter {
    private WeakReference gfj;

    public WeakSingleEmitter(SingleEmitter singleEmitter0) {
    }

    @Override  // io.reactivex.SingleEmitter
    public boolean Mm(Throwable throwable0) {
    }

    @Override  // io.reactivex.SingleEmitter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // io.reactivex.SingleEmitter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        if(this.gfj.get() != null) {
            ((SingleEmitter)this.gfj.get()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cancellable0);
        }
    }

    @Override  // io.reactivex.SingleEmitter
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.SingleEmitter
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.SingleEmitter
    public void onSuccess(Object object0) {
        if(this.gfj.get() != null) {
            ((SingleEmitter)this.gfj.get()).onSuccess(object0);
        }
    }
}

