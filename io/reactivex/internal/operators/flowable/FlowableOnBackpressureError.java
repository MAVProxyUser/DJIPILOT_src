package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureError extends AbstractFlowableWithUpstream {
    static final class BackpressureErrorSubscriber extends AtomicLong implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        private static final long serialVersionUID;
        Subscription upstream;

        BackpressureErrorSubscriber(Subscriber subscriber0) {
            this.downstream = subscriber0;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    public FlowableOnBackpressureError(Flowable flowable0) {
        super(flowable0);
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new BackpressureErrorSubscriber(subscriber0));
    }
}

