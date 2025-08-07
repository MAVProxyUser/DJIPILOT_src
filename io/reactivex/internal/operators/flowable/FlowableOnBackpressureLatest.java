package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureLatest extends AbstractFlowableWithUpstream {
    static final class BackpressureLatestSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        volatile boolean cancelled;
        final AtomicReference current;
        volatile boolean done;
        final Subscriber downstream;
        Throwable error;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;

        BackpressureLatestSubscriber(Subscriber subscriber0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0, AtomicReference atomicReference0) {
            if(this.cancelled) {
                atomicReference0.lazySet(null);
                return true;
            }
            if(z) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    atomicReference0.lazySet(null);
                    subscriber0.onError(throwable0);
                    return true;
                }
                if(z1) {
                    subscriber0.onComplete();
                    return true;
                }
            }
            return false;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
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
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(this.requested, v);
                this.drain();
            }
        }
    }

    public FlowableOnBackpressureLatest(Flowable flowable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new BackpressureLatestSubscriber(subscriber0));
    }
}

