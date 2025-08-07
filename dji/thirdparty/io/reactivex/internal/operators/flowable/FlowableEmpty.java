package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableEmpty extends Flowable implements ScalarCallable {
    public static final Flowable INSTANCE;

    static {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

