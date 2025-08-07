package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWindowBoundarySupplier extends AbstractFlowableWithUpstream {
    static final class WindowBoundaryInnerSubscriber extends DisposableSubscriber {
        boolean done;
        final WindowBoundaryMainSubscriber nkA;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber flowableWindowBoundarySupplier$WindowBoundaryMainSubscriber0) {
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
    }

    static final class WindowBoundaryMainSubscriber extends AtomicInteger implements FlowableSubscriber, Runnable, Subscription {
        final AtomicReference boundarySubscriber;
        final int capacityHint;
        volatile boolean done;
        final Subscriber downstream;
        long emitted;
        final AtomicThrowable errors;
        static final WindowBoundaryInnerSubscriber nkB;
        static final Object nku;
        final Callable other;
        final MpscLinkedQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final AtomicBoolean stopWindows;
        Subscription upstream;
        UnicastProcessor window;
        final AtomicInteger windows;

        static {
        }

        WindowBoundaryMainSubscriber(Subscriber subscriber0, int v, Callable callable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowBoundaryInnerSubscriber flowableWindowBoundarySupplier$WindowBoundaryInnerSubscriber0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(this.stopWindows.compareAndSet(false, true)) {
                this.disposeBoundary();
                if(this.windows.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        void disposeBoundary() {
        }

        void drain() {
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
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
            if(this.windows.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    final int capacityHint;
    final Callable other;

    public FlowableWindowBoundarySupplier(Flowable flowable0, Callable callable0, int v) {
        super(flowable0);
        this.other = callable0;
        this.capacityHint = v;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

