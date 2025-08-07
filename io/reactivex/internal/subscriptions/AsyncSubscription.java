package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public final class AsyncSubscription extends AtomicLong implements Disposable, Subscription {
    final AtomicReference actual;
    final AtomicReference resource;
    private static final long serialVersionUID;

    public AsyncSubscription() {
    }

    public AsyncSubscription(Disposable disposable0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public boolean replaceResource(Disposable disposable0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }

    public boolean setResource(Disposable disposable0) {
    }

    public void setSubscription(Subscription subscription0) {
    }
}

