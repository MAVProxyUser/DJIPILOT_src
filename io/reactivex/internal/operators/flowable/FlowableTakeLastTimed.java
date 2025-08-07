package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTakeLastTimed extends AbstractFlowableWithUpstream {
    static final class TakeLastTimedSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        volatile boolean cancelled;
        final long count;
        final boolean delayError;
        volatile boolean done;
        final Subscriber downstream;
        Throwable error;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final long time;
        final TimeUnit unit;
        Subscription upstream;

        TakeLastTimedSubscriber(Subscriber subscriber0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Subscriber subscriber0, boolean z1) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber0 = this.downstream;
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
            boolean z = this.delayError;
            int v = 1;
            do {
                if(this.done) {
                    if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spscLinkedArrayQueue0.isEmpty(), subscriber0, z)) {
                        return;
                    }
                    long v1 = this.requested.get();
                    long v2 = 0L;
                    while(true) {
                    label_11:
                        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spscLinkedArrayQueue0.peek() == null, subscriber0, z)) {
                            return;
                        }
                        if(v1 != v2) {
                            spscLinkedArrayQueue0.poll();
                            subscriber0.onNext(spscLinkedArrayQueue0.poll());
                            ++v2;
                            goto label_11;
                        }
                        if(v2 != 0L) {
                            BackpressureHelper.produced(this.requested, v2);
                            break;
                        }
                        break;
                    }
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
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
    }

    final int bufferSize;
    final long count;
    final boolean delayError;
    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public FlowableTakeLastTimed(Flowable flowable0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

