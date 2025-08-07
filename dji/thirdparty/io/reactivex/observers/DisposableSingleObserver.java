package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public abstract class DisposableSingleObserver implements SingleObserver, Disposable {
    final AtomicReference s;

    public DisposableSingleObserver() {
        this.s = new AtomicReference();
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected void onStart() {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable0) {
    }
}

