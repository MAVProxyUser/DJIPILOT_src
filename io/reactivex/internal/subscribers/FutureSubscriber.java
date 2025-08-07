package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public final class FutureSubscriber extends CountDownLatch implements FlowableSubscriber, Future, Subscription {
    Throwable error;
    final AtomicReference upstream;
    Object value;

    public FutureSubscriber() {
        super(1);
        this.upstream = new AtomicReference();
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override
    public boolean cancel(boolean z) {
        Subscription subscription0;
        do {
            subscription0 = (Subscription)this.upstream.get();
            if(subscription0 == this || subscription0 == SubscriptionHelper.CANCELLED) {
                return false;
            }
        }
        while(!this.upstream.compareAndSet(subscription0, SubscriptionHelper.CANCELLED));
        if(subscription0 != null) {
            subscription0.cancel();
        }
        this.countDown();
        return true;
    }

    @Override
    public Object get() throws InterruptedException, ExecutionException {
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
    }

    @Override
    public boolean isCancelled() {
    }

    @Override
    public boolean isDone() {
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

