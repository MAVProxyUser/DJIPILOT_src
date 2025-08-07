package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class FlowableFromFuture extends Flowable {
    final Future future;
    final long timeout;
    final TimeUnit unit;

    public FlowableFromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

