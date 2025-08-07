package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableFlatMapMaybe extends AbstractFlowableWithUpstream {
    static final class FlatMapMaybeSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final class InnerObserver extends AtomicReference implements MaybeObserver, Disposable {
            private static final long serialVersionUID;

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        final AtomicInteger active;
        final Subscriber actual;
        volatile boolean cancelled;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        final AtomicReference queue;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        FlatMapMaybeSubscriber(Subscriber subscriber0, Function function0, boolean z, int v) {
            this.actual = subscriber0;
            this.mapper = function0;
            this.delayErrors = z;
            this.maxConcurrency = v;
            this.requested = new AtomicLong();
            this.set = new CompositeDisposable();
            this.errors = new AtomicThrowable();
            this.active = new AtomicInteger(1);
            this.queue = new AtomicReference();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void clear() {
        }

        void drain() {
        }

        void drainLoop() {
        }

        SpscLinkedArrayQueue getOrCreateQueue() {
        }

        void innerComplete(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0) {
        }

        void innerError(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0, Throwable throwable0) {
        }

        void innerSuccess(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0, Object object0) {
            this.set.delete(flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0);
            if(this.get() == 0) {
                int v = 1;
                if(!this.compareAndSet(0, 1)) {
                    goto label_30;
                }
                if(this.active.decrementAndGet() != 0) {
                    v = 0;
                }
                if(this.requested.get() == 0L) {
                    SpscLinkedArrayQueue spscLinkedArrayQueue1 = this.getOrCreateQueue();
                    synchronized(spscLinkedArrayQueue1) {
                        spscLinkedArrayQueue1.offer(object0);
                    }
                }
                else {
                    this.actual.onNext(object0);
                    SpscLinkedArrayQueue spscLinkedArrayQueue0 = (SpscLinkedArrayQueue)this.queue.get();
                    if(v != 0 && (spscLinkedArrayQueue0 == null || (spscLinkedArrayQueue0.isEmpty()))) {
                        Throwable throwable0 = this.errors.terminate();
                        if(throwable0 != null) {
                            this.actual.onError(throwable0);
                            return;
                        }
                        this.actual.onComplete();
                        return;
                    }
                    BackpressureHelper.produced(this.requested, 1L);
                    if(this.maxConcurrency != 0x7FFFFFFF) {
                        this.s.request(1L);
                    }
                }
                if(this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
            label_30:
                SpscLinkedArrayQueue spscLinkedArrayQueue2 = this.getOrCreateQueue();
                synchronized(spscLinkedArrayQueue2) {
                    spscLinkedArrayQueue2.offer(object0);
                }
                this.active.decrementAndGet();
                if(this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                this.actual.onSubscribe(this);
                int v = this.maxConcurrency;
                if(v == 0x7FFFFFFF) {
                    subscription0.request(0x7FFFFFFFFFFFFFFFL);
                    return;
                }
                subscription0.request(((long)v));
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public FlowableFlatMapMaybe(Publisher publisher0, Function function0, boolean z, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        this.source.subscribe(new FlatMapMaybeSubscriber(subscriber0, this.mapper, this.delayErrors, this.maxConcurrency));
    }
}

