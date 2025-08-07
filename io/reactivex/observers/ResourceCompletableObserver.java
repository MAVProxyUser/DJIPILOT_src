package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceCompletableObserver implements CompletableObserver, Disposable {
    private final ListCompositeDisposable noJ;
    private final AtomicReference upstream;

    public final void Wwwwwwwwwwwwwwww(Disposable disposable0) {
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

    @Override  // io.reactivex.CompletableObserver
    public final void onSubscribe(Disposable disposable0) {
        Class class0 = this.getClass();
        boolean z = !EndConsumerHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.upstream, disposable0, class0);
    }
}

