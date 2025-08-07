package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingSubscriber extends AtomicReference implements Subscriber, Subscription {
    public static final Object TERMINATED;
    final Queue queue;
    private static final long serialVersionUID;

    static {
    }

    public BlockingSubscriber(Queue queue0) {
        this.queue = queue0;
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    public boolean isCancelled() {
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
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }
}

