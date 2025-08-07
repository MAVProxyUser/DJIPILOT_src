package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;

public final class FlowableFromCallable extends Flowable implements Callable {
    final Callable callable;

    public FlowableFromCallable(Callable callable0) {
    }

    @Override
    public Object call() throws Exception {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        Object object0;
        DeferredScalarSubscription deferredScalarSubscription0 = new DeferredScalarSubscription(subscriber0);
        subscriber0.onSubscribe(deferredScalarSubscription0);
        try {
            object0 = ObjectHelper.requireNonNull(this.callable.call(), "The callable returned a null value");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            subscriber0.onError(throwable0);
            return;
        }
        deferredScalarSubscription0.complete(object0);
    }
}

