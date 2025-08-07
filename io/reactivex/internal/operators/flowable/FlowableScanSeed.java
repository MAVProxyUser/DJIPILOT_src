package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableScanSeed extends AbstractFlowableWithUpstream {
    static final class ScanSeedSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        final BiFunction accumulator;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final Subscriber downstream;
        Throwable error;
        final int limit;
        final int prefetch;
        final SimplePlainQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;
        Object value;

        ScanSeedSubscriber(Subscriber subscriber0, BiFunction biFunction0, Object object0, int v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber0 = this.downstream;
            SimplePlainQueue simplePlainQueue0 = this.queue;
            int v = this.limit;
            int v1 = this.consumed;
            int v2 = 1;
            do {
                long v3 = this.requested.get();
                long v4 = 0L;
                while(true) {
                label_9:
                    int v5 = Long.compare(v4, v3);
                    if(v5 == 0) {
                        break;
                    }
                    if(this.cancelled) {
                        simplePlainQueue0.clear();
                        return;
                    }
                    boolean z = this.done;
                    if(z) {
                        Throwable throwable0 = this.error;
                        if(throwable0 != null) {
                            simplePlainQueue0.clear();
                            subscriber0.onError(throwable0);
                            return;
                        }
                    }
                    Object object0 = simplePlainQueue0.poll();
                    int v6 = object0 == null ? 1 : 0;
                    if((z) && v6 != 0) {
                        subscriber0.onComplete();
                        return;
                    }
                    if(v6 != 0) {
                        break;
                    }
                    subscriber0.onNext(object0);
                    ++v4;
                    ++v1;
                    if(v1 != v) {
                        goto label_9;
                    }
                    this.upstream.request(((long)v));
                    v1 = 0;
                }
                if(v5 == 0 && (this.done)) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        simplePlainQueue0.clear();
                        subscriber0.onError(throwable1);
                        return;
                    }
                    if(simplePlainQueue0.isEmpty()) {
                        subscriber0.onComplete();
                        return;
                    }
                }
                if(v4 != 0L) {
                    BackpressureHelper.produced(this.requested, v4);
                }
                this.consumed = v1;
                v2 = this.addAndGet(-v2);
            }
            while(v2 != 0);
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

    final BiFunction accumulator;
    final Callable seedSupplier;

    public FlowableScanSeed(Flowable flowable0, Callable callable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        Object object0;
        try {
            object0 = ObjectHelper.requireNonNull(this.seedSupplier.call(), "The seed supplied is null");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, subscriber0);
            return;
        }
        Flowable flowable0 = this.nja;
        int v = FlowableScanSeed.bufferSize();
        flowable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ScanSeedSubscriber(subscriber0, this.accumulator, object0, v));
    }
}

