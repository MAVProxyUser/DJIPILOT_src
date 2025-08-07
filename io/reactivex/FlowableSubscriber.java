package io.reactivex;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public interface FlowableSubscriber extends Subscriber {
    @Override  // org.reactivestreams.Subscriber
    void onSubscribe(Subscription arg1);
}

