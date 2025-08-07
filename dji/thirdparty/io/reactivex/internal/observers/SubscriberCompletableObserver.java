package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class SubscriberCompletableObserver implements CompletableObserver, Subscription {
    Disposable d;
    final Subscriber subscriber;

    public SubscriberCompletableObserver(Subscriber subscriber0) {
        this.subscriber = subscriber0;
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }
}

