package io.reactivex.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

public abstract class DisposableSingleObserver implements SingleObserver, Disposable {
    final AtomicReference upstream;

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
        Class class0 = this.getClass();
        boolean z = !EndConsumerHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.upstream, disposable0, class0);
    }
}

