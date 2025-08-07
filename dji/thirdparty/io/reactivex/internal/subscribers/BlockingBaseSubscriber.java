package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.CountDownLatch;

public abstract class BlockingBaseSubscriber extends CountDownLatch implements Subscriber {
    volatile boolean cancelled;
    Throwable error;
    Subscription s;
    Object value;

    public final Object blockingGet() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public final void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription0) {
    }
}

