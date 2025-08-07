package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceObserver implements Observer, Disposable {
    private final ListCompositeDisposable noJ;
    private final AtomicReference upstream;

    public final void Wwwwwwwwwwwwwwww(Disposable disposable0) {
        ObjectHelper.requireNonNull(disposable0, "resource is null");
        this.noJ.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(((Disposable)this.upstream.get()));
    }

    protected void onStart() {
    }

    @Override  // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable0) {
    }
}

