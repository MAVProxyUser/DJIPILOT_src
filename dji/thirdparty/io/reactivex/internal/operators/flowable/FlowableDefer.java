package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;

public final class FlowableDefer extends Flowable {
    final Callable supplier;

    public FlowableDefer(Callable callable0) {
        this.supplier = callable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

