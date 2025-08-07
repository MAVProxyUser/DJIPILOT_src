package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;

public final class FlowableError extends Flowable {
    final Callable errorSupplier;

    public FlowableError(Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

