package io.reactivex.disposables;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SerialDisposable implements Disposable {
    final AtomicReference resource;

    public SerialDisposable() {
    }

    public SerialDisposable(Disposable disposable0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public Disposable eiy() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((Disposable)this.resource.get()));
    }

    public boolean replace(Disposable disposable0) {
    }
}

