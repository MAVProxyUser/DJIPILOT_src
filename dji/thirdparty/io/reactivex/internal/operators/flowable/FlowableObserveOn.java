package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.exceptions.MissingBackpressureException;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableObserveOn extends AbstractFlowableWithUpstream {
    static abstract class BaseObserveOnSubscriber extends BasicIntQueueSubscription implements Subscriber, Runnable {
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
        Subscription s;
        private static final long serialVersionUID;
        int sourceMode;
        final Worker worker;

        BaseObserveOnSubscriber(Worker scheduler$Worker0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void cancel() {
            if(this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.s.cancel();
            this.worker.dispose();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        final boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.queue.clear();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
            if(this.done) {
                return;
            }
            if(this.sourceMode == 2) {
                this.trySchedule();
                return;
            }
            if(!this.queue.offer(object0)) {
                this.s.cancel();
                this.error = new MissingBackpressureException("Queue is full?!");
                this.done = true;
            }
            this.trySchedule();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
        }

        @Override
        public final void run() {
            if(this.outputFused) {
                this.runBackfused();
                return;
            }
            if(this.sourceMode == 1) {
                this.runSync();
                return;
            }
            this.runAsync();
        }

        abstract void runAsync();

        abstract void runBackfused();

        abstract void runSync();

        final void trySchedule() {
        }
    }

    static final class ObserveOnConditionalSubscriber extends BaseObserveOnSubscriber {
        final ConditionalSubscriber actual;
        long consumed;
        private static final long serialVersionUID;

        ObserveOnConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Worker scheduler$Worker0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runAsync() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runBackfused() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runSync() {
        }
    }

    static final class ObserveOnSubscriber extends BaseObserveOnSubscriber implements Subscriber {
        final Subscriber actual;
        private static final long serialVersionUID;

        ObserveOnSubscriber(Subscriber subscriber0, Worker scheduler$Worker0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            Object object0 = this.queue.poll();
            if(object0 != null && this.sourceMode != 1) {
                long v = this.produced + 1L;
                if(v == ((long)this.limit)) {
                    this.produced = 0L;
                    this.s.request(v);
                    return object0;
                }
                this.produced = v;
            }
            return object0;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runAsync() {
            Object object0;
            Subscriber subscriber0 = this.actual;
            SimpleQueue simpleQueue0 = this.queue;
            long v = this.produced;
            int v1 = 1;
            while(true) {
            label_4:
                long v2 = this.requested.get();
                while(true) {
                label_5:
                    int v3 = Long.compare(v, v2);
                    if(v3 == 0) {
                        break;
                    }
                    boolean z = this.done;
                    try {
                        object0 = simpleQueue0.poll();
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwIfFatal(throwable0);
                        this.s.cancel();
                        simpleQueue0.clear();
                        subscriber0.onError(throwable0);
                        this.worker.dispose();
                        return;
                    }
                    boolean z1 = object0 == null;
                    if(this.checkTerminated(z, z1, subscriber0)) {
                        return;
                    }
                    if(z1) {
                        break;
                    }
                    subscriber0.onNext(object0);
                    ++v;
                    if(v != ((long)this.limit)) {
                        goto label_5;
                    }
                    if(v2 != 0x7FFFFFFFFFFFFFFFL) {
                        v2 = this.requested.addAndGet(-v);
                    }
                    this.s.request(v);
                    v = 0L;
                }
                if(v3 == 0 && (this.checkTerminated(this.done, simpleQueue0.isEmpty(), subscriber0))) {
                    return;
                }
                int v4 = this.get();
                if(v1 == v4) {
                    this.produced = v;
                    v1 = this.addAndGet(-v1);
                    if(v1 != 0) {
                        goto label_4;
                    }
                    return;
                }
                v1 = v4;
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runBackfused() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
        void runSync() {
        }
    }

    final boolean delayError;
    final int prefetch;
    final Scheduler scheduler;

    public FlowableObserveOn(Publisher publisher0, Scheduler scheduler0, boolean z, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

