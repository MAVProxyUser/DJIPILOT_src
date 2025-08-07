package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableObserveOn extends AbstractFlowableWithUpstream {
    static abstract class BaseObserveOnSubscriber extends BasicIntQueueSubscription implements FlowableSubscriber, Runnable {
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        boolean outputFused;
        final int prefetch;
        long produced;
        SimpleQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        int sourceMode;
        Subscription upstream;
        final Worker worker;

        BaseObserveOnSubscriber(Worker scheduler$Worker0, boolean z, int v) {
        }

        final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0) {
            if(this.cancelled) {
                this.clear();
                return true;
            }
            if(z) {
                if(!this.delayError) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        this.cancelled = true;
                        this.clear();
                        subscriber0.onError(throwable1);
                        this.worker.dispose();
                        return true;
                    }
                    if(z1) {
                        this.cancelled = true;
                        subscriber0.onComplete();
                        this.worker.dispose();
                        return true;
                    }
                }
                else if(z1) {
                    this.cancelled = true;
                    Throwable throwable0 = this.error;
                    if(throwable0 == null) {
                        subscriber0.onComplete();
                    }
                    else {
                        subscriber0.onError(throwable0);
                    }
                    this.worker.dispose();
                    return true;
                }
            }
            return false;
        }

        @Override  // org.reactivestreams.Subscription
        public final void cancel() {
            if(this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
            if(this.done) {
                return;
            }
            if(this.sourceMode == 2) {
                this.trySchedule();
                return;
            }
            if(!this.queue.offer(object0)) {
                this.upstream.cancel();
                this.error = new MissingBackpressureException("Queue is full?!");
                this.done = true;
            }
            this.trySchedule();
        }

        @Override  // org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
            if((v & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override
        public final void run() {
        }

        abstract void runAsync();

        abstract void runBackfused();

        abstract void runSync();

        final void trySchedule() {
        }
    }

    static final class ObserveOnConditionalSubscriber extends BaseObserveOnSubscriber {
        long consumed;
        final ConditionalSubscriber downstream;
        private static final long serialVersionUID;

        ObserveOnConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Worker scheduler$Worker0, boolean z, int v) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runAsync() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runBackfused() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runSync() {
        }
    }

    static final class ObserveOnSubscriber extends BaseObserveOnSubscriber implements FlowableSubscriber {
        final Subscriber downstream;
        private static final long serialVersionUID;

        ObserveOnSubscriber(Subscriber subscriber0, Worker scheduler$Worker0, boolean z, int v) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                if((subscription0 instanceof QueueSubscription)) {
                    int v = ((QueueSubscription)subscription0).requestFusion(7);
                    if(v == 1) {
                        this.sourceMode = 1;
                        this.queue = (QueueSubscription)subscription0;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if(v == 2) {
                        this.sourceMode = 2;
                        this.queue = (QueueSubscription)subscription0;
                        this.downstream.onSubscribe(this);
                        subscription0.request(((long)this.prefetch));
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                subscription0.request(((long)this.prefetch));
            }
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runAsync() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runBackfused() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runSync() {
            Object object0;
            Subscriber subscriber0 = this.downstream;
            SimpleQueue simpleQueue0 = this.queue;
            long v = this.produced;
            int v1 = 1;
            while(true) {
            label_4:
                long v2 = this.requested.get();
                while(v != v2) {
                    try {
                        object0 = simpleQueue0.poll();
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwIfFatal(throwable0);
                        this.cancelled = true;
                        this.upstream.cancel();
                        subscriber0.onError(throwable0);
                        this.worker.dispose();
                        return;
                    }
                    if(this.cancelled) {
                        return;
                    }
                    if(object0 == null) {
                        this.cancelled = true;
                        subscriber0.onComplete();
                        this.worker.dispose();
                        return;
                    }
                    subscriber0.onNext(object0);
                    ++v;
                }
                if(this.cancelled) {
                    return;
                }
                if(simpleQueue0.isEmpty()) {
                    this.cancelled = true;
                    subscriber0.onComplete();
                    this.worker.dispose();
                    return;
                }
                int v3 = this.get();
                if(v1 == v3) {
                    this.produced = v;
                    v1 = this.addAndGet(-v1);
                    if(v1 != 0) {
                        goto label_4;
                    }
                    return;
                }
                v1 = v3;
            }
        }
    }

    final boolean delayError;
    final int prefetch;
    final Scheduler scheduler;

    public FlowableObserveOn(Flowable flowable0, Scheduler scheduler0, boolean z, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

