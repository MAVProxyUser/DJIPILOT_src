package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapSingle extends Flowable {
    static final class ConcatMapSingleSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class ConcatMapSingleObserver extends AtomicReference implements SingleObserver {
            final ConcatMapSingleSubscriber parent;
            private static final long serialVersionUID;

            ConcatMapSingleObserver(ConcatMapSingleSubscriber flowableConcatMapSingle$ConcatMapSingleSubscriber0) {
            }

            void dispose() {
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

        static final int STATE_ACTIVE;
        static final int STATE_INACTIVE;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final Subscriber downstream;
        long emitted;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final ConcatMapSingleObserver inner;
        Object item;
        final Function mapper;
        static final int nlm;
        final int prefetch;
        final SimplePlainQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        volatile int state;
        Subscription upstream;

        ConcatMapSingleSubscriber(Subscriber subscriber0, Function function0, int v, ErrorMode errorMode0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.inner.dispose();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        void drain() {
        }

        void fL(Object object0) {
        }

        void innerError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                if(this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                this.state = 0;
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                if(this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.dispose();
                }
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
    }

    final ErrorMode errorMode;
    final Function mapper;
    final Flowable nja;
    final int prefetch;

    public FlowableConcatMapSingle(Flowable flowable0, Function function0, ErrorMode errorMode0, int v) {
        this.nja = flowable0;
        this.mapper = function0;
        this.errorMode = errorMode0;
        this.prefetch = v;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

