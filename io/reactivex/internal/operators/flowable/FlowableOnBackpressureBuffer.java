package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureBuffer extends AbstractFlowableWithUpstream {
    static final class BackpressureBufferSubscriber extends BasicIntQueueSubscription implements FlowableSubscriber {
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final Subscriber downstream;
        Throwable error;
        final Action onOverflow;
        boolean outputFused;
        final SimplePlainQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;

        BackpressureBufferSubscriber(Subscriber subscriber0, int v, boolean z, boolean z1, Action action0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if(this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void drain() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(!this.queue.offer(object0)) {
                this.upstream.cancel();
                MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Buffer is full");
                try {
                    this.onOverflow.run();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    missingBackpressureException0.initCause(throwable0);
                }
                this.onError(missingBackpressureException0);
                return;
            }
            if(this.outputFused) {
                this.downstream.onNext(null);
                return;
            }
            this.drain();
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return this.queue.poll();
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            if(!this.outputFused && (SubscriptionHelper.validate(v))) {
                BackpressureHelper.add(this.requested, v);
                this.drain();
            }
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Action onOverflow;
    final boolean unbounded;

    public FlowableOnBackpressureBuffer(Flowable flowable0, int v, boolean z, boolean z1, Action action0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

