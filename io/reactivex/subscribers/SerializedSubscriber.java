package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class SerializedSubscriber implements FlowableSubscriber, Subscription {
    static final int QUEUE_LINK_SIZE;
    final boolean delayError;
    volatile boolean done;
    final Subscriber downstream;
    boolean emitting;
    AppendOnlyLinkedArrayList queue;
    Subscription upstream;

    public SerializedSubscriber(Subscriber subscriber0) {
        this(subscriber0, false);
    }

    public SerializedSubscriber(Subscriber subscriber0, boolean z) {
        this.downstream = subscriber0;
        this.delayError = z;
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    void emitLoop() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
        if(SubscriptionHelper.validate(this.upstream, subscription0)) {
            this.upstream = subscription0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }
}

