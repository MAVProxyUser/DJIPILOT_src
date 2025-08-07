package dji.thirdparty.io.reactivex.processors;

import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

final class SerializedProcessor extends FlowableProcessor {
    final FlowableProcessor actual;
    volatile boolean done;
    boolean emitting;
    AppendOnlyLinkedArrayList queue;

    SerializedProcessor(FlowableProcessor flowableProcessor0) {
    }

    void emitLoop() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
        return this.actual.hasThrowable();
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

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

