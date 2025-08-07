package dji.thirdparty.io.reactivex.subscribers;

import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class SafeSubscriber implements Subscriber, Subscription {
    final Subscriber actual;
    boolean done;
    Subscription s;

    public SafeSubscriber(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    void onCompleteNoSubscription() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    void onNextNoSubscription() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }
}

