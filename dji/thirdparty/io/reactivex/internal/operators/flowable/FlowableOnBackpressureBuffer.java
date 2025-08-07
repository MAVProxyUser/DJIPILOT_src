package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.exceptions.MissingBackpressureException;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscArrayQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableOnBackpressureBuffer extends AbstractFlowableWithUpstream {
    static final class BackpressureBufferSubscriber extends BasicIntQueueSubscription implements Subscriber {
        final Subscriber actual;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final Action onOverflow;
        boolean outputFused;
        final SimplePlainQueue queue;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;

        BackpressureBufferSubscriber(Subscriber subscriber0, int v, boolean z, boolean z1, Action action0) {
            this.requested = new AtomicLong();
            this.actual = subscriber0;
            this.onOverflow = action0;
            this.delayError = z1;
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = z ? new SpscLinkedArrayQueue(v) : new SpscArrayQueue(v);
            this.queue = spscLinkedArrayQueue0;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void drain() {
            if(this.getAndIncrement() == 0) {
                SimplePlainQueue simplePlainQueue0 = this.queue;
                Subscriber subscriber0 = this.actual;
                int v = 1;
                do {
                label_4:
                    if(this.checkTerminated(this.done, simplePlainQueue0.isEmpty(), subscriber0)) {
                        return;
                    }
                    long v1 = this.requested.get();
                    long v2;
                    for(v2 = 0L; true; ++v2) {
                        int v3 = Long.compare(v2, v1);
                        if(v3 == 0) {
                            break;
                        }
                        boolean z = this.done;
                        Object object0 = simplePlainQueue0.poll();
                        boolean z1 = object0 == null;
                        if(this.checkTerminated(z, z1, subscriber0)) {
                            return;
                        }
                        if(z1) {
                            break;
                        }
                        subscriber0.onNext(object0);
                    }
                    if(v3 == 0 && (this.checkTerminated(this.done, simplePlainQueue0.isEmpty(), subscriber0))) {
                        return;
                    }
                    if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                        this.requested.addAndGet(-v2);
                    }
                    v = this.addAndGet(-v);
                    if(v != 0) {
                        goto label_4;
                    }
                    return;
                }
                while(true);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            this.done = true;
            if(this.outputFused) {
                this.actual.onError(throwable0);
                return;
            }
            this.drain();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(!this.queue.offer(object0)) {
                this.s.cancel();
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
                this.actual.onNext(null);
                return;
            }
            this.drain();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                this.actual.onSubscribe(this);
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(!this.outputFused && (SubscriptionHelper.validate(v))) {
                BackpressureHelper.add(this.requested, v);
                this.drain();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Action onOverflow;
    final boolean unbounded;

    public FlowableOnBackpressureBuffer(Publisher publisher0, int v, boolean z, boolean z1, Action action0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

