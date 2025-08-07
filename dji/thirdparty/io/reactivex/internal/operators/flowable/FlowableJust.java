package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable;
import dji.thirdparty.io.reactivex.internal.subscriptions.ScalarSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableJust extends Flowable implements ScalarCallable {
    private final Object value;

    public FlowableJust(Object object0) {
        this.value = object0;
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        subscriber0.onSubscribe(new ScalarSubscription(subscriber0, this.value));
    }
}

