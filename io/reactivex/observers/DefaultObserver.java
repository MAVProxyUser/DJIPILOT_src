package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public abstract class DefaultObserver implements Observer {
    private Disposable upstream;

    protected final void cancel() {
    }

    protected void onStart() {
    }

    @Override  // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
    }
}

