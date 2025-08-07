package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class StrictSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
    volatile boolean done;
    final Subscriber downstream;
    final AtomicThrowable error;
    final AtomicBoolean once;
    final AtomicLong requested;
    private static final long serialVersionUID;
    final AtomicReference upstream;

    public StrictSubscriber(Subscriber subscriber0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
        HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.downstream, object0, this, this.error);
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }
}

