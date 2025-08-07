package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableFlatMapMaybe extends AbstractFlowableWithUpstream {
    static final class FlatMapMaybeSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        final class InnerObserver extends AtomicReference implements MaybeObserver, Disposable {
            private static final long serialVersionUID;

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        final AtomicInteger active;
        volatile boolean cancelled;
        final boolean delayErrors;
        final Subscriber downstream;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        final AtomicReference queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        Subscription upstream;

        FlatMapMaybeSubscriber(Subscriber subscriber0, Function function0, boolean z, int v) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0, Object object0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0, Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void clear() {
        }

        void drain() {
            if(this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }

        void drainLoop() {
        }

        SpscLinkedArrayQueue eiW() {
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

    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public FlowableFlatMapMaybe(Flowable flowable0, Function function0, boolean z, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

