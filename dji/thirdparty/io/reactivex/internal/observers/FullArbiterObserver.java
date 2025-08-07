package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.ObserverFullArbiter;

public final class FullArbiterObserver implements Observer {
    final ObserverFullArbiter arbiter;
    Disposable s;

    public FullArbiterObserver(ObserverFullArbiter observerFullArbiter0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }
}

