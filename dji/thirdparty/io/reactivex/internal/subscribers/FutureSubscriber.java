package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class FutureSubscriber extends CountDownLatch implements Subscriber, Subscription, Future {
    Throwable error;
    final AtomicReference s;
    Object value;

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override
    public boolean cancel(boolean z) {
        Subscription subscription0;
        do {
            subscription0 = (Subscription)this.s.get();
            if(subscription0 == this || subscription0 == SubscriptionHelper.CANCELLED) {
                return false;
            }
        }
        while(!this.s.compareAndSet(subscription0, SubscriptionHelper.CANCELLED));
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

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
        if(SubscriptionHelper.setOnce(this.s, subscription0)) {
            subscription0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }
}

