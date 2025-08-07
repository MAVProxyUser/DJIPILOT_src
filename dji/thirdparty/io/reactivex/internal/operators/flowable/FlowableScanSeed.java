package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import dji.thirdparty.io.reactivex.internal.subscriptions.EmptySubscription;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;

public final class FlowableScanSeed extends AbstractFlowableWithUpstream {
    static final class ScanSeedSubscriber extends SinglePostCompleteSubscriber {
        final BiFunction accumulator;
        private static final long serialVersionUID;

        ScanSeedSubscriber(Subscriber subscriber0, BiFunction biFunction0, Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.complete(this.value);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    final BiFunction accumulator;
    final Callable seedSupplier;

    public FlowableScanSeed(Publisher publisher0, Callable callable0, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        Object object0;
        try {
            object0 = ObjectHelper.requireNonNull(this.seedSupplier.call(), "The seed supplied is null");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, subscriber0);
            return;
        }
        this.source.subscribe(new ScanSeedSubscriber(subscriber0, this.accumulator, object0));
    }
}

