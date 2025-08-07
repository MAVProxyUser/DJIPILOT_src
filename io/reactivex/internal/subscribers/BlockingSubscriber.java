package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public final class BlockingSubscriber extends AtomicReference implements FlowableSubscriber, Subscription {
    public static final Object TERMINATED;
    final Queue queue;
    private static final long serialVersionUID;

    static {
    }

    public BlockingSubscriber(Queue queue0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    public boolean isCancelled() {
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
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }
}

