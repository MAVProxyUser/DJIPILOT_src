package io.reactivex.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceSingleObserver implements SingleObserver, Disposable {
    private final ListCompositeDisposable noJ;
    private final AtomicReference upstream;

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

    @Override  // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable0) {
    }
}

