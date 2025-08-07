package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import java.util.concurrent.atomic.AtomicReference;

public final class InnerQueuedObserver extends AtomicReference implements Observer, Disposable {
    volatile boolean done;
    int fusionMode;
    final InnerQueuedObserverSupport parent;
    final int prefetch;
    SimpleQueue queue;
    private static final long serialVersionUID;

    public InnerQueuedObserver(InnerQueuedObserverSupport innerQueuedObserverSupport0, int v) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((Disposable)this.get()));
    }

    public boolean isDone() {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    public SimpleQueue queue() {
    }

    public void setDone() {
    }
}

