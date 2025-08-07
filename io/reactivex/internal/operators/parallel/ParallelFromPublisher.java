package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelFromPublisher extends ParallelFlowable {
    static final class ParallelDispatcher extends AtomicInteger implements FlowableSubscriber {
        final class RailSubscription implements Subscription {
            final int j;
            final int m;
            final ParallelDispatcher nmS;

            RailSubscription(ParallelDispatcher parallelFromPublisher$ParallelDispatcher0, int v, int v1) {
            }

            @Override  // org.reactivestreams.Subscription
            public void cancel() {
                if(this.nmS.requests.compareAndSet(this.j + this.m, 0L, 1L)) {
                    this.nmS.cancel(this.m + this.m);
                }
            }

            @Override  // org.reactivestreams.Subscription
            public void request(long v) {
            }
        }

        volatile boolean cancelled;
        volatile boolean done;
        final long[] emissions;
        Throwable error;
        int index;
        final int limit;
        final int prefetch;
        int produced;
        SimpleQueue queue;
        final AtomicLongArray requests;
        private static final long serialVersionUID;
        int sourceMode;
        final AtomicInteger subscriberCount;
        final Subscriber[] subscribers;
        Subscription upstream;

        ParallelDispatcher(Subscriber[] arr_subscriber, int v) {
        }

        void cancel(int v) {
        }

        void drain() {
        }

        void drainAsync() {
        }

        void ejm() {
        }

        void ejn() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            this.done = true;
            this.drain();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.sourceMode == 0 && !this.queue.offer(object0)) {
                this.upstream.cancel();
                this.onError(new MissingBackpressureException("Queue is full?"));
                return;
            }
            this.drain();
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final int nmR;
    final int prefetch;
    final Publisher source;

    public ParallelFromPublisher(Publisher publisher0, int v, int v1) {
        this.source = publisher0;
        this.nmR = v;
        this.prefetch = v1;
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

