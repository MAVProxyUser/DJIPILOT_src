package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class SequentialDisposable extends AtomicReference implements Disposable {
    private static final long serialVersionUID;

    public SequentialDisposable() {
    }

    public SequentialDisposable(Disposable disposable0) {
        this.lazySet(disposable0);
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public boolean replace(Disposable disposable0) {
        return DisposableHelper.replace(this, disposable0);
    }

    public boolean update(Disposable disposable0) {
    }
}

