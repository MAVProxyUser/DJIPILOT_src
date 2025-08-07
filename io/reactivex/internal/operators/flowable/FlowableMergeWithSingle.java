package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableMergeWithSingle extends AbstractFlowableWithUpstream {
    static final class MergeWithObserver extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class OtherObserver extends AtomicReference implements SingleObserver {
            final MergeWithObserver parent;
            private static final long serialVersionUID;

            OtherObserver(MergeWithObserver flowableMergeWithSingle$MergeWithObserver0) {
                this.parent = flowableMergeWithSingle$MergeWithObserver0;
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
                this.parent.otherError(throwable0);
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

        volatile boolean cancelled;
        int consumed;
        final Subscriber downstream;
        long emitted;
        final AtomicThrowable error;
        final int limit;
        volatile boolean mainDone;
        final AtomicReference mainSubscription;
        static final int njR;
        static final int njS;
        final OtherObserver otherObserver;
        volatile int otherState;
        final int prefetch;
        volatile SimplePlainQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Object singleItem;

        MergeWithObserver(Subscriber subscriber0) {
            this.downstream = subscriber0;
            this.mainSubscription = new AtomicReference();
            this.otherObserver = new OtherObserver(this);
            this.error = new AtomicThrowable();
            this.requested = new AtomicLong();
            this.prefetch = Flowable.bufferSize();
            this.limit = this.prefetch - (this.prefetch >> 2);
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
        }

        void drainLoop() {
        }

        SimplePlainQueue eiZ() {
            SimplePlainQueue simplePlainQueue0 = this.queue;
            if(simplePlainQueue0 == null) {
                simplePlainQueue0 = new SpscArrayQueue(Flowable.bufferSize());
                this.queue = simplePlainQueue0;
            }
            return simplePlainQueue0;
        }

        void fK(Object object0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.error.addThrowable(throwable0)) {
                SubscriptionHelper.cancel(this.mainSubscription);
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.compareAndSet(0, 1)) {
                long v = this.emitted;
                if(this.requested.get() == v) {
                    this.eiZ().offer(object0);
                }
                else {
                    SimplePlainQueue simplePlainQueue0 = this.queue;
                    if(simplePlainQueue0 != null && !simplePlainQueue0.isEmpty()) {
                        simplePlainQueue0.offer(object0);
                    }
                    else {
                        this.emitted = v + 1L;
                        this.downstream.onNext(object0);
                        int v1 = this.consumed + 1;
                        if(v1 == this.limit) {
                            this.consumed = 0;
                            ((Subscription)this.mainSubscription.get()).request(((long)v1));
                        }
                        else {
                            this.consumed = v1;
                        }
                    }
                }
                if(this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                this.eiZ().offer(object0);
                if(this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            SubscriptionHelper.setOnce(this.mainSubscription, subscription0, ((long)this.prefetch));
        }

        void otherError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final SingleSource other;

    public FlowableMergeWithSingle(Flowable flowable0, SingleSource singleSource0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

