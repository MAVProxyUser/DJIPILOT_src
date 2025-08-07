package io.reactivex.disposables;

import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.OpenHashSet;

public final class CompositeDisposable implements Disposable, DisposableContainer {
    volatile boolean disposed;
    OpenHashSet nhY;

    public CompositeDisposable() {
    }

    public CompositeDisposable(Iterable iterable0) {
    }

    public CompositeDisposable(Disposable[] arr_disposable) {
    }

    @Override  // io.reactivex.internal.disposables.DisposableContainer
    public boolean Wwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        ObjectHelper.requireNonNull(disposable0, "Disposable item is null");
        if(this.disposed) {
            return false;
        }
        synchronized(this) {
            return this.disposed ? false : this.nhY != null && (this.nhY.remove(disposable0));
        }
    }

    @Override  // io.reactivex.internal.disposables.DisposableContainer
    public boolean Wwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // io.reactivex.internal.disposables.DisposableContainer
    public boolean Wwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OpenHashSet openHashSet0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable[] arr_disposable) {
    }

    public void clear() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public int size() {
    }
}

