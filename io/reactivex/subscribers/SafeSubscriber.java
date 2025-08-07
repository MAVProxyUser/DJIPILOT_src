package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class SafeSubscriber implements FlowableSubscriber, Subscription {
    boolean done;
    final Subscriber downstream;
    Subscription upstream;

    public SafeSubscriber(Subscriber subscriber0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
    }

    void onCompleteNoSubscription() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    void onNextNoSubscription() {
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }
}

