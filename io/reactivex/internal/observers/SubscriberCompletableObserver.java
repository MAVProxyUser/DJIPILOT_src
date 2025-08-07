package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class SubscriberCompletableObserver implements CompletableObserver, Subscription {
    final Subscriber subscriber;
    Disposable upstream;

    public SubscriberCompletableObserver(Subscriber subscriber0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onComplete() {
        this.subscriber.onComplete();
    }

    @Override  // io.reactivex.CompletableObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }
}

