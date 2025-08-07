package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import java.util.List;

public final class ListCompositeDisposable implements Disposable, DisposableContainer {
    volatile boolean disposed;
    List resources;

    public ListCompositeDisposable() {
    }

    public ListCompositeDisposable(Iterable iterable0) {
    }

    public ListCompositeDisposable(Disposable[] arr_disposable) {
    }

    @Override  // io.reactivex.internal.disposables.DisposableContainer
    public boolean Wwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // io.reactivex.internal.disposables.DisposableContainer
    public boolean Wwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // io.reactivex.internal.disposables.DisposableContainer
    public boolean Wwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable[] arr_disposable) {
    }

    public void clear() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    void dispose(List list0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }
}

