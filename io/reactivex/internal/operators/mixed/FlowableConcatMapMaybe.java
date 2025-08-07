package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapMaybe extends Flowable {
    static final class ConcatMapMaybeSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class ConcatMapMaybeObserver extends AtomicReference implements MaybeObserver {
            final ConcatMapMaybeSubscriber parent;
            private static final long serialVersionUID;

            ConcatMapMaybeObserver(ConcatMapMaybeSubscriber flowableConcatMapMaybe$ConcatMapMaybeSubscriber0) {
            }

            void dispose() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
                this.parent.innerError(throwable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.MaybeObserver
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
        final ConcatMapMaybeObserver inner;
        Object item;
        final Function mapper;
        static final int nlm;
        final int prefetch;
        final SimplePlainQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        volatile int state;
        Subscription upstream;

        ConcatMapMaybeSubscriber(Subscriber subscriber0, Function function0, int v, ErrorMode errorMode0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
        }

        void fL(Object object0) {
            this.item = object0;
            this.state = 2;
            this.drain();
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
            BackpressureHelper.add(this.requested, v);
            this.drain();
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final Flowable nja;
    final int prefetch;

    public FlowableConcatMapMaybe(Flowable flowable0, Function function0, ErrorMode errorMode0, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

