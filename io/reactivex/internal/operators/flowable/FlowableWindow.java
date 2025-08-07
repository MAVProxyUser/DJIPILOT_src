package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Processor;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWindow extends AbstractFlowableWithUpstream {
    static final class WindowExactSubscriber extends AtomicInteger implements FlowableSubscriber, Runnable, Subscription {
        final int bufferSize;
        final Subscriber downstream;
        long index;
        final AtomicBoolean once;
        private static final long serialVersionUID;
        final long size;
        Subscription upstream;
        UnicastProcessor window;

        WindowExactSubscriber(Subscriber subscriber0, long v, int v1) {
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

    static final class WindowOverlapSubscriber extends AtomicInteger implements FlowableSubscriber, Runnable, Subscription {
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final Subscriber downstream;
        Throwable error;
        final AtomicBoolean firstRequest;
        long index;
        final AtomicBoolean once;
        long produced;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final long size;
        final long skip;
        Subscription upstream;
        final ArrayDeque windows;
        final AtomicInteger wip;

        WindowOverlapSubscriber(Subscriber subscriber0, long v, long v1, int v2) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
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
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            for(Object object0: this.windows) {
                ((Processor)object0).onError(throwable0);
            }
            this.windows.clear();
            this.error = throwable0;
            this.done = true;
            this.drain();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            long v = this.index;
            if(v == 0L && !this.cancelled) {
                this.getAndIncrement();
                UnicastProcessor unicastProcessor0 = UnicastProcessor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bufferSize, this);
                this.windows.offer(unicastProcessor0);
                this.queue.offer(unicastProcessor0);
                this.drain();
            }
            for(Object object1: this.windows) {
                ((Processor)object1).onNext(object0);
            }
            long v1 = this.produced + 1L;
            if(v1 == this.size) {
                this.produced = v1 - this.skip;
                Processor processor0 = (Processor)this.windows.poll();
                if(processor0 != null) {
                    processor0.onComplete();
                }
            }
            else {
                this.produced = v1;
            }
            if(v + 1L == this.skip) {
                this.index = 0L;
                return;
            }
            this.index = v + 1L;
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(this.requested, v);
                if(!this.firstRequest.get() && (this.firstRequest.compareAndSet(false, true))) {
                    long v1 = BackpressureHelper.multiplyCap(this.skip, v - 1L);
                    this.upstream.request(BackpressureHelper.addCap(this.size, v1));
                }
                else {
                    long v2 = BackpressureHelper.multiplyCap(this.skip, v);
                    this.upstream.request(v2);
                }
                this.drain();
            }
        }

        @Override
        public void run() {
            if(this.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    static final class WindowSkipSubscriber extends AtomicInteger implements FlowableSubscriber, Runnable, Subscription {
        final int bufferSize;
        final Subscriber downstream;
        final AtomicBoolean firstRequest;
        long index;
        final AtomicBoolean once;
        private static final long serialVersionUID;
        final long size;
        final long skip;
        Subscription upstream;
        UnicastProcessor window;

        WindowSkipSubscriber(Subscriber subscriber0, long v, long v1, int v2) {
            super(1);
            this.downstream = subscriber0;
            this.size = v;
            this.skip = v1;
            this.once = new AtomicBoolean();
            this.firstRequest = new AtomicBoolean();
            this.bufferSize = v2;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(this.once.compareAndSet(false, true)) {
                this.run();
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            UnicastProcessor unicastProcessor0 = this.window;
            if(unicastProcessor0 != null) {
                this.window = null;
                unicastProcessor0.onError(throwable0);
            }
            this.downstream.onError(throwable0);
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

    final int bufferSize;
    final long size;
    final long skip;

    public FlowableWindow(Flowable flowable0, long v, long v1, int v2) {
        super(flowable0);
        this.size = v;
        this.skip = v1;
        this.bufferSize = v2;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

