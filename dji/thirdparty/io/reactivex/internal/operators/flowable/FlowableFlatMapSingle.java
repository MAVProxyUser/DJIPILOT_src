package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableFlatMapSingle extends AbstractFlowableWithUpstream {
    static final class FlatMapSingleSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final class InnerObserver extends AtomicReference implements SingleObserver, Disposable {
            private static final long serialVersionUID;

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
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

        FlatMapSingleSubscriber(Subscriber subscriber0, Function function0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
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

        SpscLinkedArrayQueue getOrCreateQueue() {
        }

        void innerError(InnerObserver flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0, Throwable throwable0) {
        }

        void innerSuccess(InnerObserver flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0, Object object0) {
            this.set.delete(flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0);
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
            this.active.decrementAndGet();
            this.drain();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            SingleSource singleSource0;
            try {
                singleSource0 = (SingleSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null SingleSource");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.s.cancel();
                this.onError(throwable0);
                return;
            }
            this.active.getAndIncrement();
            InnerObserver flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0 = new InnerObserver(this);
            this.set.add(flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0);
            singleSource0.subscribe(flowableFlatMapSingle$FlatMapSingleSubscriber$InnerObserver0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public FlowableFlatMapSingle(Publisher publisher0, Function function0, boolean z, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

