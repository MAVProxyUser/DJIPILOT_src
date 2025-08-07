package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableConcatArray extends Flowable {
    static final class ConcatArraySubscriber extends SubscriptionArbiter implements Subscriber {
        final Subscriber actual;
        final boolean delayError;
        List errors;
        int index;
        long produced;
        private static final long serialVersionUID;
        final Publisher[] sources;
        final AtomicInteger wip;

        ConcatArraySubscriber(Publisher[] arr_publisher, boolean z, Subscriber subscriber0) {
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

    final boolean delayError;
    final Publisher[] sources;

    public FlowableConcatArray(Publisher[] arr_publisher, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

