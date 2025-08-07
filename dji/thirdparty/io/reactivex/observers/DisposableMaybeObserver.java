package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public abstract class DisposableMaybeObserver implements MaybeObserver, Disposable {
    final AtomicReference s;

    public DisposableMaybeObserver() {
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

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver
    public final void onSubscribe(Disposable disposable0) {
    }
}

