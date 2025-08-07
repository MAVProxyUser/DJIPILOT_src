package io.reactivex.observers;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceMaybeObserver implements MaybeObserver, Disposable {
    private final ListCompositeDisposable noJ;
    private final AtomicReference upstream;

    public ResourceMaybeObserver() {
        this.upstream = new AtomicReference();
        this.noJ = new ListCompositeDisposable();
    }

    public final void Wwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected void onStart() {
    }

    @Override  // io.reactivex.MaybeObserver
    public final void onSubscribe(Disposable disposable0) {
    }
}

