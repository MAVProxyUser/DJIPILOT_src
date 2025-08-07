package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import java.util.concurrent.atomic.AtomicReference;

public final class CancellableDisposable extends AtomicReference implements Disposable {
    private static final long serialVersionUID;

    public CancellableDisposable(Cancellable cancellable0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.get() == null;
    }
}

