package io.reactivex.internal.operators.flowable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public final class FlowableFlatMapCompletableCompletable extends Completable implements FuseToFlowable {
    static final class FlatMapCompletableMainSubscriber extends AtomicInteger implements FlowableSubscriber, Disposable {
        final class InnerObserver extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            InnerObserver(FlatMapCompletableMainSubscriber flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final boolean delayErrors;
        volatile boolean disposed;
        final CompletableObserver downstream;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        Subscription upstream;

        FlatMapCompletableMainSubscriber(CompletableObserver completableObserver0, Function function0, boolean z, int v) {
            this.downstream = completableObserver0;
            this.mapper = function0;
            this.delayErrors = z;
            this.errors = new AtomicThrowable();
            this.set = new CompositeDisposable();
            this.maxConcurrency = v;
            this.lazySet(1);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
            this.upstream.cancel();
            this.set.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.set.isDisposed();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(!this.errors.addThrowable(throwable0)) {
                RxJavaPlugins.onError(throwable0);
            }
            else if(this.delayErrors) {
                if(this.decrementAndGet() == 0) {
                    Throwable throwable1 = this.errors.terminate();
                    this.downstream.onError(throwable1);
                    return;
                }
                if(this.maxConcurrency != 0x7FFFFFFF) {
                    this.upstream.request(1L);
                    return;
                }
            }
            else {
                this.dispose();
                if(this.getAndSet(0) > 0) {
                    Throwable throwable2 = this.errors.terminate();
                    this.downstream.onError(throwable2);
                    return;
                }
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
                int v = this.maxConcurrency;
                if(v == 0x7FFFFFFF) {
                    subscription0.request(0x7FFFFFFFFFFFFFFFL);
                    return;
                }
                subscription0.request(((long)v));
            }
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;
    final Flowable nja;

    public FlowableFlatMapCompletableCompletable(Flowable flowable0, Function function0, boolean z, int v) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new FlowableFlatMapCompletable(this.nja, this.mapper, this.delayErrors, this.maxConcurrency));
    }
}

