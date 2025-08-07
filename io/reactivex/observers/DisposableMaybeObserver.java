package io.reactivex.observers;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

public abstract class DisposableMaybeObserver implements MaybeObserver, Disposable {
    final AtomicReference upstream;

    public DisposableMaybeObserver() {
        this.upstream = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    protected void onStart() {
    }

    @Override  // io.reactivex.MaybeObserver
    public final void onSubscribe(Disposable disposable0) {
        Class class0 = this.getClass();
        boolean z = !EndConsumerHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.upstream, disposable0, class0);
    }
}

