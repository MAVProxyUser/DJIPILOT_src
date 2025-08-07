package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;

public final class MaterializeSingleObserver implements CompletableObserver, MaybeObserver, SingleObserver, Disposable {
    final SingleObserver downstream;
    Disposable upstream;

    public MaterializeSingleObserver(SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
        this.upstream.dispose();
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
        Notification notification0 = Notification.eij();
        this.downstream.onSuccess(notification0);
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
        Notification notification0 = Notification.fD(object0);
        this.downstream.onSuccess(notification0);
    }
}

