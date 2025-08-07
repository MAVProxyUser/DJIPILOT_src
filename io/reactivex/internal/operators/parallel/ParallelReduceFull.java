package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelReduceFull extends Flowable {
    static final class ParallelReduceFullInnerSubscriber extends AtomicReference implements FlowableSubscriber {
        boolean done;
        final ParallelReduceFullMainSubscriber parent;
        final BiFunction reducer;
        private static final long serialVersionUID;
        Object value;

        ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber parallelReduceFull$ParallelReduceFullMainSubscriber0, BiFunction biFunction0) {
        }

        void cancel() {
            SubscriptionHelper.cancel(this);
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
    }

    static final class ParallelReduceFullMainSubscriber extends DeferredScalarSubscription {
        final AtomicReference current;
        final AtomicReference error;
        final BiFunction reducer;
        final AtomicInteger remaining;
        private static final long serialVersionUID;
        final ParallelReduceFullInnerSubscriber[] subscribers;

        ParallelReduceFullMainSubscriber(Subscriber subscriber0, int v, BiFunction biFunction0) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        SlotPair fN(Object object0) {
        }

        void fO(Object object0) {
            if(object0 != null) {
                while(true) {
                    SlotPair parallelReduceFull$SlotPair0 = this.fN(object0);
                    if(parallelReduceFull$SlotPair0 == null) {
                        break;
                    }
                    try {
                        object0 = ObjectHelper.requireNonNull(this.reducer.apply(parallelReduceFull$SlotPair0.first, parallelReduceFull$SlotPair0.second), "The reducer returned a null value");
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwIfFatal(throwable0);
                        this.innerError(throwable0);
                        return;
                    }
                }
            }
            if(this.remaining.decrementAndGet() == 0) {
                SlotPair parallelReduceFull$SlotPair1 = (SlotPair)this.current.get();
                this.current.lazySet(null);
                if(parallelReduceFull$SlotPair1 != null) {
                    this.complete(parallelReduceFull$SlotPair1.first);
                    return;
                }
                this.downstream.onComplete();
            }
        }

        void innerError(Throwable throwable0) {
        }
    }

    static final class SlotPair extends AtomicInteger {
        Object first;
        final AtomicInteger releaseIndex;
        Object second;
        private static final long serialVersionUID;

        SlotPair() {
            this.releaseIndex = new AtomicInteger();
        }

        int ejp() {
        }

        boolean ejq() {
        }
    }

    final ParallelFlowable nmN;
    final BiFunction reducer;

    public ParallelReduceFull(ParallelFlowable parallelFlowable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

