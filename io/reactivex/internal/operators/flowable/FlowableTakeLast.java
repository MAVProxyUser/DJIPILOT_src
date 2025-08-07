package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTakeLast extends AbstractFlowableWithUpstream {
    static final class TakeLastSubscriber extends ArrayDeque implements FlowableSubscriber, Subscription {
        volatile boolean cancelled;
        final int count;
        volatile boolean done;
        final Subscriber downstream;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;
        final AtomicInteger wip;

        TakeLastSubscriber(Subscriber subscriber0, int v) {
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
            this.downstream.onError(throwable0);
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

    final int count;

    public FlowableTakeLast(Flowable flowable0, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

