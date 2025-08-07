package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableMergeWithMaybe extends AbstractFlowableWithUpstream {
    static final class MergeWithObserver extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class OtherObserver extends AtomicReference implements MaybeObserver {
            final MergeWithObserver parent;
            private static final long serialVersionUID;

            OtherObserver(MergeWithObserver flowableMergeWithMaybe$MergeWithObserver0) {
                this.parent = flowableMergeWithMaybe$MergeWithObserver0;
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
                this.parent.otherError(throwable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }

            @Override  // io.reactivex.MaybeObserver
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
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
        }

        void drainLoop() {
        }

        SimplePlainQueue eiZ() {
        }

        void fK(Object object0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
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
        }

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final MaybeSource other;

    public FlowableMergeWithMaybe(Flowable flowable0, MaybeSource maybeSource0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

