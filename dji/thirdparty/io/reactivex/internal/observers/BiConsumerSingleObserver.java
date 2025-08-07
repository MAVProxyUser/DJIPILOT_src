package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import java.util.concurrent.atomic.AtomicReference;

public final class BiConsumerSingleObserver extends AtomicReference implements SingleObserver, Disposable {
    final BiConsumer onCallback;
    private static final long serialVersionUID;

    public BiConsumerSingleObserver(BiConsumer biConsumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }
}

