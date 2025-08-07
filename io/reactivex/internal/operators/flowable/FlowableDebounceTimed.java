package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableDebounceTimed extends AbstractFlowableWithUpstream {
    static final class DebounceEmitter extends AtomicReference implements Disposable, Runnable {
        final long idx;
        final AtomicBoolean once;
        final DebounceTimedSubscriber parent;
        private static final long serialVersionUID;
        final Object value;

        DebounceEmitter(Object object0, long v, DebounceTimedSubscriber flowableDebounceTimed$DebounceTimedSubscriber0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void emit() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == DisposableHelper.DISPOSED;
        }

        @Override
        public void run() {
        }

        public void setResource(Disposable disposable0) {
        }
    }

    static final class DebounceTimedSubscriber extends AtomicLong implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        volatile long index;
        private static final long serialVersionUID;
        final long timeout;
        Disposable timer;
        final TimeUnit unit;
        Subscription upstream;
        final Worker worker;

        DebounceTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Object object0, DebounceEmitter flowableDebounceTimed$DebounceEmitter0) {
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
    }

    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public FlowableDebounceTimed(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

