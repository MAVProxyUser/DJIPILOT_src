package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWindowBoundary extends AbstractFlowableWithUpstream {
    static final class WindowBoundaryInnerSubscriber extends DisposableSubscriber {
        boolean done;
        final WindowBoundaryMainSubscriber nkt;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber flowableWindowBoundary$WindowBoundaryMainSubscriber0) {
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
        final WindowBoundaryInnerSubscriber boundarySubscriber;
        final int capacityHint;
        volatile boolean done;
        final Subscriber downstream;
        long emitted;
        final AtomicThrowable errors;
        static final Object nku;
        final MpscLinkedQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final AtomicBoolean stopWindows;
        final AtomicReference upstream;
        UnicastProcessor window;
        final AtomicInteger windows;

        static {
        }

        WindowBoundaryMainSubscriber(Subscriber subscriber0, int v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
        }

        void ejf() {
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.boundarySubscriber.dispose();
            this.done = true;
            this.drain();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.boundarySubscriber.dispose();
            if(this.errors.addThrowable(throwable0)) {
                this.done = true;
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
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

    final int capacityHint;
    final Publisher other;

    public FlowableWindowBoundary(Flowable flowable0, Publisher publisher0, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

