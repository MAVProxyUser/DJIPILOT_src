package dji.thirdparty.io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;

abstract class ReferenceDisposable extends AtomicReference implements Disposable {
    private static final long serialVersionUID;

    ReferenceDisposable(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected abstract void onDisposed(Object arg1);
}

