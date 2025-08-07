package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableReduce extends AbstractFlowableWithUpstream {
    static final class ReduceSubscriber extends DeferredScalarSubscription implements Subscriber {
        final BiFunction reducer;
        Subscription s;
        private static final long serialVersionUID;

        ReduceSubscriber(Subscriber subscriber0, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.s == SubscriptionHelper.CANCELLED) {
                return;
            }
            this.s = SubscriptionHelper.CANCELLED;
            Object object0 = this.value;
            if(object0 != null) {
                this.complete(object0);
                return;
            }
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.s == SubscriptionHelper.CANCELLED) {
                return;
            }
            Object object1 = this.value;
            if(object1 == null) {
                this.value = object0;
                return;
            }
            try {
                this.value = ObjectHelper.requireNonNull(this.reducer.apply(object1, object0), "The reducer returned a null value");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.s.cancel();
                this.onError(throwable0);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final BiFunction reducer;

    public FlowableReduce(Publisher publisher0, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

