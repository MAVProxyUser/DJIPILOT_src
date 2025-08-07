package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public abstract class DeferredScalarObserver extends DeferredScalarDisposable implements Observer {
    protected Disposable s;
    private static final long serialVersionUID;

    public DeferredScalarObserver(Observer observer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.observers.DeferredScalarDisposable
    public void dispose() {
        super.dispose();
        this.s.dispose();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
        Object object0 = this.value;
        if(object0 != null) {
            this.value = null;
            this.complete(object0);
            return;
        }
        this.complete();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
        this.value = null;
        this.error(throwable0);
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }
}

