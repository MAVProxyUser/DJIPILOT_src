package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;

public final class FlowableTake extends AbstractFlowableWithUpstream {
    static final class TakeSubscriber extends AtomicBoolean implements Subscriber, Subscription {
        final Subscriber actual;
        boolean done;
        final long limit;
        long remaining;
        private static final long serialVersionUID;
        Subscription subscription;

        TakeSubscriber(Subscriber subscriber0, long v) {
            this.actual = subscriber0;
            this.limit = v;
            this.remaining = v;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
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

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(!SubscriptionHelper.validate(v)) {
                return;
            }
            if(!this.get() && (this.compareAndSet(false, true)) && v >= this.limit) {
                this.subscription.request(0x7FFFFFFFFFFFFFFFL);
                return;
            }
            this.subscription.request(v);
        }
    }

    final long limit;

    public FlowableTake(Publisher publisher0, long v) {
        super(publisher0);
        this.limit = v;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

