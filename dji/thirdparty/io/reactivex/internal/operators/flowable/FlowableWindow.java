package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.processors.UnicastProcessor;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableWindow extends AbstractFlowableWithUpstream {
    static final class WindowExactSubscriber extends AtomicInteger implements Subscriber, Subscription, Runnable {
        final Subscriber actual;
        final int bufferSize;
        boolean done;
        long index;
        final AtomicBoolean once;
        Subscription s;
        private static final long serialVersionUID;
        final long size;
        UnicastProcessor window;

        WindowExactSubscriber(Subscriber subscriber0, long v, int v1) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            if(this.once.compareAndSet(false, true)) {
                this.run();
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
            if(this.decrementAndGet() == 0) {
                this.s.cancel();
            }
        }
    }

    static final class WindowOverlapSubscriber extends AtomicInteger implements Subscriber, Subscription, Runnable {
        final Subscriber actual;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        final AtomicBoolean firstRequest;
        long index;
        final AtomicBoolean once;
        long produced;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;
        final long size;
        final long skip;
        final ArrayDeque windows;
        final AtomicInteger wip;

        WindowOverlapSubscriber(Subscriber subscriber0, long v, long v1, int v2) {
            super(1);
            this.actual = subscriber0;
            this.size = v;
            this.skip = v1;
            this.queue = new SpscLinkedArrayQueue(v2);
            this.windows = new ArrayDeque();
            this.once = new AtomicBoolean();
            this.firstRequest = new AtomicBoolean();
            this.requested = new AtomicLong();
            this.wip = new AtomicInteger();
            this.bufferSize = v2;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
            if(this.cancelled) {
                spscLinkedArrayQueue0.clear();
                return true;
            }
            if(z) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    spscLinkedArrayQueue0.clear();
                    subscriber0.onError(throwable0);
                    return true;
                }
                if(z1) {
                    subscriber0.onComplete();
                    return true;
                }
            }
            return false;
        }

        void drain() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
            if(this.decrementAndGet() == 0) {
                this.s.cancel();
            }
        }
    }

    static final class WindowSkipSubscriber extends AtomicInteger implements Subscriber, Subscription, Runnable {
        final Subscriber actual;
        final int bufferSize;
        boolean done;
        final AtomicBoolean firstRequest;
        long index;
        final AtomicBoolean once;
        Subscription s;
        private static final long serialVersionUID;
        final long size;
        final long skip;
        UnicastProcessor window;

        WindowSkipSubscriber(Subscriber subscriber0, long v, long v1, int v2) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
            if(this.decrementAndGet() == 0) {
                this.s.cancel();
            }
        }
    }

    final int bufferSize;
    final long size;
    final long skip;

    public FlowableWindow(Publisher publisher0, long v, long v1, int v2) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        long v = this.skip;
        long v1 = this.size;
        if(v == v1) {
            this.source.subscribe(new WindowExactSubscriber(subscriber0, this.size, this.bufferSize));
            return;
        }
        if(v > v1) {
            this.source.subscribe(new WindowSkipSubscriber(subscriber0, this.size, this.skip, this.bufferSize));
            return;
        }
        this.source.subscribe(new WindowOverlapSubscriber(subscriber0, this.size, this.skip, this.bufferSize));
    }
}

