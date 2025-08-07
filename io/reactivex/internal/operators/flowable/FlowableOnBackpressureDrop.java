package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureDrop extends AbstractFlowableWithUpstream implements Consumer {
    static final class BackpressureDropSubscriber extends AtomicLong implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final Consumer onDrop;
        private static final long serialVersionUID;
        Subscription upstream;

        BackpressureDropSubscriber(Subscriber subscriber0, Consumer consumer0) {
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
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Consumer onDrop;

    public FlowableOnBackpressureDrop(Flowable flowable0) {
    }

    public FlowableOnBackpressureDrop(Flowable flowable0, Consumer consumer0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    @Override  // io.reactivex.functions.Consumer
    public void accept(Object object0) {
    }
}

