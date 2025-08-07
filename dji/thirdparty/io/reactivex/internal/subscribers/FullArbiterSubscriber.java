package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.io.reactivex.internal.subscriptions.FullArbiter;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FullArbiterSubscriber implements Subscriber {
    final FullArbiter arbiter;
    Subscription s;

    public FullArbiterSubscriber(FullArbiter fullArbiter0) {
        this.arbiter = fullArbiter0;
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
}

