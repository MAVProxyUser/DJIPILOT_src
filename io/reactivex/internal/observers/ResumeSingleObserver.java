package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class ResumeSingleObserver implements SingleObserver {
    final SingleObserver downstream;
    final AtomicReference parent;

    public ResumeSingleObserver(AtomicReference atomicReference0, SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }
}

