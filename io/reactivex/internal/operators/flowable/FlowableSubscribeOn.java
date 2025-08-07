package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSubscribeOn extends AbstractFlowableWithUpstream {
    static final class SubscribeOnSubscriber extends AtomicReference implements FlowableSubscriber, Runnable, Subscription {
        static final class Request implements Runnable {
            final long n;
            final Subscription upstream;

            Request(Subscription subscription0, long v) {
                this.upstream = subscription0;
                this.n = v;
            }

            @Override
            public void run() {
            }
        }

        final Subscriber downstream;
        final boolean nonScheduledRequests;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Publisher source;
        final AtomicReference upstream;
        final Worker worker;

        SubscribeOnSubscriber(Subscriber subscriber0, Worker scheduler$Worker0, Publisher publisher0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Subscription subscription0) {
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
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.setOnce(this.upstream, subscription0)) {
                long v = this.requested.getAndSet(0L);
                if(v != 0L) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, subscription0);
                }
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
            this.lazySet(Thread.currentThread());
            Publisher publisher0 = this.source;
            this.source = null;
            publisher0.subscribe(this);
        }
    }

    final boolean nonScheduledRequests;
    final Scheduler scheduler;

    public FlowableSubscribeOn(Flowable flowable0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

