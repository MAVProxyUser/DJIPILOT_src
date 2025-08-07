package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class AsyncSubscription extends AtomicLong implements Disposable, Subscription {
    final AtomicReference actual;
    final AtomicReference resource;
    private static final long serialVersionUID;

    public AsyncSubscription() {
        this.resource = new AtomicReference();
        this.actual = new AtomicReference();
    }

    public AsyncSubscription(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean replaceResource(Disposable disposable0) {
        return DisposableHelper.replace(this.resource, disposable0);
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }

    public boolean setResource(Disposable disposable0) {
    }

    public void setSubscription(Subscription subscription0) {
    }
}

