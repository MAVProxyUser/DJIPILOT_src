package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.MissingBackpressureException;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscArrayQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableConcat extends Completable {
    static final class CompletableConcatSubscriber extends AtomicInteger implements Disposable, Subscriber {
        static final class ConcatInnerObserver extends AtomicReference implements CompletableObserver {
            final CompletableConcatSubscriber parent;
            private static final long serialVersionUID;

            ConcatInnerObserver(CompletableConcatSubscriber completableConcat$CompletableConcatSubscriber0) {
                this.parent = completableConcat$CompletableConcatSubscriber0;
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

        volatile boolean active;
        final CompletableObserver actual;
        int consumed;
        volatile boolean done;
        final ConcatInnerObserver inner;
        final int limit;
        final AtomicBoolean once;
        final int prefetch;
        SimpleQueue queue;
        Subscription s;
        private static final long serialVersionUID;
        int sourceFused;

        CompletableConcatSubscriber(CompletableObserver completableObserver0, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.inner);
                this.actual.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        public void onNext(CompletableSource completableSource0) {
            if(this.sourceFused == 0 && !this.queue.offer(completableSource0)) {
                this.onError(new MissingBackpressureException());
                return;
            }
            this.drain();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                long v = this.prefetch == 0x7FFFFFFF ? 0x7FFFFFFFFFFFFFFFL : ((long)this.prefetch);
                if((subscription0 instanceof QueueSubscription)) {
                    int v1 = ((QueueSubscription)subscription0).requestFusion(3);
                    if(v1 == 1) {
                        this.sourceFused = 1;
                        this.queue = (QueueSubscription)subscription0;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if(v1 == 2) {
                        this.sourceFused = 2;
                        this.queue = (QueueSubscription)subscription0;
                        this.actual.onSubscribe(this);
                        subscription0.request(v);
                        return;
                    }
                }
                int v2 = this.prefetch;
                this.queue = v2 == 0x7FFFFFFF ? new SpscLinkedArrayQueue(0x80) : new SpscArrayQueue(v2);
                this.actual.onSubscribe(this);
                subscription0.request(v);
            }
        }

        void request() {
        }
    }

    final int prefetch;
    final Publisher sources;

    public CompletableConcat(Publisher publisher0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

