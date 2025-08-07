package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;

public abstract class DefaultObserver implements Observer {
    private Disposable s;

    protected final void cancel() {
    }

    protected void onStart() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
        if(DisposableHelper.validate(this.s, disposable0)) {
            this.s = disposable0;
        }
    }
}

