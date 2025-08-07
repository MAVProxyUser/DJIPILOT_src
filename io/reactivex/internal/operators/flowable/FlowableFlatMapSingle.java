package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableFlatMapSingle extends AbstractFlowableWithUpstream {
    static final class FlatMapSingleSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        final class InnerObserver extends AtomicReference implements SingleObserver, Disposable {
            private static final long serialVersionUID;

            InnerObserver(FlatMapSingleSubscriber flowableFlatMapSingle$FlatMapSingleSubscriber0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }

            @Override  // io.reactivex.SingleObserver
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

        FlatMapSingleSubscriber(Subscriber subscriber0, Function function0, boolean z, int v) {
            this.downstream = subscriber0;
            this.mapper = function0;
            this.delayErrors = z;
            this.maxConcurrency = v;
            this.requested = new AtomicLong();
            this.set = new CompositeDisposable();
            this.errors = new AtomicThrowable();
            this.active = new AtomicInteger(1);
            this.queue = new AtomicReference();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0, Object object0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0, Throwable throwable0) {
            this.set.Wwwwwwwwwwwwwwwwwwwwww(flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0);
            if(this.errors.addThrowable(throwable0)) {
                if(!this.delayErrors) {
                    this.upstream.cancel();
                    this.set.dispose();
                }
                else if(this.maxConcurrency != 0x7FFFFFFF) {
                    this.upstream.request(1L);
                }
                this.active.decrementAndGet();
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
        }

        void clear() {
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = (SpscLinkedArrayQueue)this.queue.get();
            if(spscLinkedArrayQueue0 != null) {
                spscLinkedArrayQueue0.clear();
            }
        }

        void drain() {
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

    public FlowableFlatMapSingle(Flowable flowable0, Function function0, boolean z, int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlatMapSingleSubscriber(subscriber0, this.mapper, this.delayErrors, this.maxConcurrency));
    }
}

