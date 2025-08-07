package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableThrottleLatest extends AbstractFlowableWithUpstream {
    static final class ThrottleLatestSubscriber extends AtomicInteger implements FlowableSubscriber, Runnable, Subscription {
        volatile boolean cancelled;
        volatile boolean done;
        final Subscriber downstream;
        final boolean emitLast;
        long emitted;
        Throwable error;
        final AtomicReference latest;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final long timeout;
        volatile boolean timerFired;
        boolean timerRunning;
        final TimeUnit unit;
        Subscription upstream;
        final Worker worker;

        ThrottleLatestSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, boolean z) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference0 = this.latest;
            AtomicLong atomicLong0 = this.requested;
            Subscriber subscriber0 = this.downstream;
            int v = 1;
            while(true) {
            label_6:
                if(this.cancelled) {
                    atomicReference0.lazySet(null);
                    return;
                }
                boolean z = this.done;
                if((z) && this.error != null) {
                    atomicReference0.lazySet(null);
                    subscriber0.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                int v1 = atomicReference0.get() == null ? 1 : 0;
                if(z) {
                    if(v1 == 0 && (this.emitLast)) {
                        Object object0 = atomicReference0.getAndSet(null);
                        long v2 = this.emitted;
                        if(v2 == atomicLong0.get()) {
                            subscriber0.onError(new MissingBackpressureException("Could not emit final value due to lack of requests"));
                        }
                        else {
                            this.emitted = v2 + 1L;
                            subscriber0.onNext(object0);
                            subscriber0.onComplete();
                        }
                    }
                    else {
                        atomicReference0.lazySet(null);
                        subscriber0.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                if(v1 == 0) {
                    goto label_36;
                }
                if(this.timerFired) {
                    this.timerRunning = false;
                    this.timerFired = false;
                    goto label_37;
                label_36:
                    if(!this.timerRunning || (this.timerFired)) {
                        goto label_40;
                    }
                }
            label_37:
                v = this.addAndGet(-v);
                if(v != 0) {
                    goto label_6;
                }
                return;
            label_40:
                Object object1 = atomicReference0.getAndSet(null);
                long v3 = this.emitted;
                if(v3 == atomicLong0.get()) {
                    break;
                }
                subscriber0.onNext(object1);
                this.emitted = v3 + 1L;
                this.timerFired = false;
                this.timerRunning = true;
                this.worker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.timeout, this.unit);
            }
            this.upstream.cancel();
            subscriber0.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            this.worker.dispose();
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

        @Override
        public void run() {
        }
    }

    final boolean emitLast;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public FlowableThrottleLatest(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

