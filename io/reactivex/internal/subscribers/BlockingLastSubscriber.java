package io.reactivex.internal.subscribers;

public final class BlockingLastSubscriber extends BlockingBaseSubscriber {
    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
        this.value = object0;
    }
}

