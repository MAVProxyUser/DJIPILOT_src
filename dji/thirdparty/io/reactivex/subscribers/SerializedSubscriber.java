package dji.thirdparty.io.reactivex.subscribers;

import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class SerializedSubscriber implements Subscriber, Subscription {
    static final int QUEUE_LINK_SIZE;
    final Subscriber actual;
    final boolean delayError;
    volatile boolean done;
    boolean emitting;
    AppendOnlyLinkedArrayList queue;
    Subscription subscription;

    public SerializedSubscriber(Subscriber subscriber0) {
    }

    public SerializedSubscriber(Subscriber subscriber0, boolean z) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    void emitLoop() {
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

