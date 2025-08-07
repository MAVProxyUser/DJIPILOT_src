package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;

public final class DisposableLambdaObserver implements Observer, Disposable {
    final Observer actual;
    final Action onDispose;
    final Consumer onSubscribe;
    Disposable s;

    public DisposableLambdaObserver(Observer observer0, Consumer consumer0, Action action0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
        this.actual.onComplete();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
        this.actual.onNext(object0);
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }
}

