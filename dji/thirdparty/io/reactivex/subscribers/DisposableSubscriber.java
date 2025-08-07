package dji.thirdparty.io.reactivex.subscribers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public abstract class DisposableSubscriber implements Disposable, Subscriber {
    final AtomicReference s;

    protected final void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected void onStart() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription0) {
    }

    protected final void request(long v) {
    }
}

