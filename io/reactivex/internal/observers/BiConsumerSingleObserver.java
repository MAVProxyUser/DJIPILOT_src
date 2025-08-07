package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class BiConsumerSingleObserver extends AtomicReference implements SingleObserver, Disposable {
    final BiConsumer onCallback;
    private static final long serialVersionUID;

    public BiConsumerSingleObserver(BiConsumer biConsumer0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }
}

