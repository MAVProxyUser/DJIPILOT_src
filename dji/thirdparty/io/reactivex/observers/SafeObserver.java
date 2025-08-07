package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public final class SafeObserver implements Observer, Disposable {
    final Observer actual;
    boolean done;
    Disposable s;

    public SafeObserver(Observer observer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.s.isDisposed();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    void onCompleteNoSubscription() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
    }

    void onNextNoSubscription() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }
}

