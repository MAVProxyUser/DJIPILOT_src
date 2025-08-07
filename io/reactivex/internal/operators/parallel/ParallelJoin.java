package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelJoin extends Flowable {
    static final class JoinInnerSubscriber extends AtomicReference implements FlowableSubscriber {
        final int limit;
        final JoinSubscriptionBase parent;
        final int prefetch;
        long produced;
        volatile SimplePlainQueue queue;
        private static final long serialVersionUID;

        JoinInnerSubscriber(JoinSubscriptionBase parallelJoin$JoinSubscriptionBase0, int v) {
            this.parent = parallelJoin$JoinSubscriptionBase0;
            this.prefetch = v;
            this.limit = v - (v >> 2);
        }

        public boolean cancel() {
            return SubscriptionHelper.cancel(this);
        }

        SimplePlainQueue ejo() {
            SimplePlainQueue simplePlainQueue0 = this.queue;
            if(simplePlainQueue0 == null) {
                simplePlainQueue0 = new SpscArrayQueue(this.prefetch);
                this.queue = simplePlainQueue0;
            }
            return simplePlainQueue0;
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.onComplete();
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

        public void request(long v) {
        }

        public void requestOne() {
        }
    }

    static final class JoinSubscription extends JoinSubscriptionBase {
        private static final long serialVersionUID;

        JoinSubscription(Subscriber subscriber0, int v, int v1) {
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoinInnerSubscriber parallelJoin$JoinInnerSubscriber0, Object object0) {
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        void drain() {
        }

        void drainLoop() {
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        public void onComplete() {
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        public void onError(Throwable throwable0) {
        }
    }

    static abstract class JoinSubscriptionBase extends AtomicInteger implements Subscription {
        volatile boolean cancelled;
        final AtomicInteger done;
        final Subscriber downstream;
        final AtomicThrowable errors;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final JoinInnerSubscriber[] subscribers;

        JoinSubscriptionBase(Subscriber subscriber0, int v, int v1) {
        }

        abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoinInnerSubscriber arg1, Object arg2);

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        void cleanup() {
        }

        abstract void drain();

        abstract void onComplete();

        abstract void onError(Throwable arg1);

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class JoinSubscriptionDelayError extends JoinSubscriptionBase {
        private static final long serialVersionUID;

        JoinSubscriptionDelayError(Subscriber subscriber0, int v, int v1) {
            super(subscriber0, v, v1);
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoinInnerSubscriber parallelJoin$JoinInnerSubscriber0, Object object0) {
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        void drain() {
        }

        void drainLoop() {
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        void onComplete() {
            this.done.decrementAndGet();
            this.drain();
        }

        @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
        void onError(Throwable throwable0) {
        }
    }

    final boolean delayErrors;
    final ParallelFlowable nmN;
    final int prefetch;

    public ParallelJoin(ParallelFlowable parallelFlowable0, int v, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        JoinSubscriptionDelayError parallelJoin$JoinSubscriptionDelayError0 = this.delayErrors ? new JoinSubscriptionDelayError(subscriber0, this.nmN.ejl(), this.prefetch) : new JoinSubscription(subscriber0, this.nmN.ejl(), this.prefetch);
        subscriber0.onSubscribe(parallelJoin$JoinSubscriptionDelayError0);
        this.nmN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parallelJoin$JoinSubscriptionDelayError0.subscribers);
    }
}

