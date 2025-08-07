package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import java.util.concurrent.CountDownLatch;
import org.reactivestreams.Subscription;

public abstract class BlockingBaseSubscriber extends CountDownLatch implements FlowableSubscriber {
    volatile boolean cancelled;
    Throwable error;
    Subscription upstream;
    Object value;

    public final Object blockingGet() {
    }

    @Override  // org.reactivestreams.Subscriber
    public final void onComplete() {
    }

    @Override  // io.reactivex.FlowableSubscriber
    public final void onSubscribe(Subscription subscription0) {
    }
}

