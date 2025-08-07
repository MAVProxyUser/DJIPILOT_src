package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.QueueDisposable;

public abstract class BasicFuseableObserver implements Observer, QueueDisposable {
    protected boolean done;
    protected final Observer downstream;
    protected QueueDisposable qd;
    protected int sourceMode;
    protected Disposable upstream;

    public BasicFuseableObserver(Observer observer0) {
    }

    protected void afterDownstream() {
    }

    protected boolean beforeDownstream() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
        this.upstream.dispose();
    }

    protected final void fail(Throwable throwable0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.qd.isEmpty();
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object object0, Object object1) {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
    }

    protected final int transitiveBoundaryFusion(int v) {
    }
}

