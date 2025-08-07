package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableOnErrorNext extends AbstractFlowableWithUpstream {
    static final class OnErrorNextSubscriber implements Subscriber {
        final Subscriber actual;
        final boolean allowFatal;
        final SubscriptionArbiter arbiter;
        boolean done;
        final Function nextSupplier;
        boolean once;

        OnErrorNextSubscriber(Subscriber subscriber0, Function function0, boolean z) {
            this.actual = subscriber0;
            this.nextSupplier = function0;
            this.allowFatal = z;
            this.arbiter = new SubscriptionArbiter();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.once = true;
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            this.arbiter.setSubscription(subscription0);
        }
    }

    final boolean allowFatal;
    final Function nextSupplier;

    public FlowableOnErrorNext(Publisher publisher0, Function function0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        OnErrorNextSubscriber flowableOnErrorNext$OnErrorNextSubscriber0 = new OnErrorNextSubscriber(subscriber0, this.nextSupplier, this.allowFatal);
        subscriber0.onSubscribe(flowableOnErrorNext$OnErrorNextSubscriber0.arbiter);
        this.source.subscribe(flowableOnErrorNext$OnErrorNextSubscriber0);
    }
}

