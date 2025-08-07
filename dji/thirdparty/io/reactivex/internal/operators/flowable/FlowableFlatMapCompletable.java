package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableFlatMapCompletable extends AbstractFlowableWithUpstream {
    static final class FlatMapCompletableMainSubscriber extends BasicIntQueueSubscription implements Subscriber {
        final class InnerConsumer extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            InnerConsumer(FlatMapCompletableMainSubscriber flowableFlatMapCompletable$FlatMapCompletableMainSubscriber0) {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final Subscriber actual;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        Subscription s;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        FlatMapCompletableMainSubscriber(Subscriber subscriber0, Function function0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void innerComplete(InnerConsumer flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0) {
        }

        void innerError(InnerConsumer flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return true;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(!this.errors.addThrowable(throwable0)) {
                RxJavaPlugins.onError(throwable0);
            }
            else if(this.delayErrors) {
                if(this.decrementAndGet() == 0) {
                    Throwable throwable1 = this.errors.terminate();
                    this.actual.onError(throwable1);
                    return;
                }
                if(this.maxConcurrency != 0x7FFFFFFF) {
                    this.s.request(1L);
                    return;
                }
            }
            else {
                this.cancel();
                if(this.getAndSet(0) > 0) {
                    Throwable throwable2 = this.errors.terminate();
                    this.actual.onError(throwable2);
                    return;
                }
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return null;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public FlowableFlatMapCompletable(Publisher publisher0, Function function0, boolean z, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

