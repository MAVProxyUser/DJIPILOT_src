package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObserverResourceWrapper extends AtomicReference implements Observer, Disposable {
    final Observer downstream;
    private static final long serialVersionUID;
    final AtomicReference upstream;

    public ObserverResourceWrapper(Observer observer0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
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
        if(DisposableHelper.setOnce(this.upstream, disposable0)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void setResource(Disposable disposable0) {
        DisposableHelper.set(this, disposable0);
    }
}

