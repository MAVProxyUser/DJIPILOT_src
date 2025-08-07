package com.dji.industry.pilot.playback.data.model;

import io.reactivex.CompletableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import java.lang.ref.WeakReference;

public class WeakCompletableEmitter implements CompletableEmitter {
    private WeakReference gfj;

    public WeakCompletableEmitter(CompletableEmitter completableEmitter0) {
        this.gfj = new WeakReference(completableEmitter0);
    }

    @Override  // io.reactivex.CompletableEmitter
    public boolean Mm(Throwable throwable0) {
    }

    @Override  // io.reactivex.CompletableEmitter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // io.reactivex.CompletableEmitter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
    }

    @Override  // io.reactivex.CompletableEmitter
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.CompletableEmitter
    public void onComplete() {
    }

    @Override  // io.reactivex.CompletableEmitter
    public void onError(Throwable throwable0) {
    }
}

