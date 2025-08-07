package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;

public final class SerializedObserver implements Observer, Disposable {
    static final int QUEUE_LINK_SIZE;
    final boolean delayError;
    volatile boolean done;
    final Observer downstream;
    boolean emitting;
    AppendOnlyLinkedArrayList queue;
    Disposable upstream;

    public SerializedObserver(Observer observer0) {
        this(observer0, false);
    }

    public SerializedObserver(Observer observer0, boolean z) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    void emitLoop() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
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
}

