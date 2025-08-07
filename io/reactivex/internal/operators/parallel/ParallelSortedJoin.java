package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelSortedJoin extends Flowable {
    static final class SortedJoinInnerSubscriber extends AtomicReference implements FlowableSubscriber {
        final int index;
        final SortedJoinSubscription parent;
        private static final long serialVersionUID;

        SortedJoinInnerSubscriber(SortedJoinSubscription parallelSortedJoin$SortedJoinSubscription0, int v) {
        }

        public void Kkkkkkkkkkkkkkkkkkk(List list0) {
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
            SubscriptionHelper.setOnce(this, subscription0, 0x7FFFFFFFFFFFFFFFL);
        }
    }

    static final class SortedJoinSubscription extends AtomicInteger implements Subscription {
        volatile boolean cancelled;
        final Comparator comparator;
        final Subscriber downstream;
        final AtomicReference error;
        final int[] indexes;
        final List[] lists;
        final AtomicInteger remaining;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final SortedJoinInnerSubscriber[] subscribers;

        SortedJoinSubscription(Subscriber subscriber0, int v, Comparator comparator0) {
            this.requested = new AtomicLong();
            this.remaining = new AtomicInteger();
            this.error = new AtomicReference();
            this.downstream = subscriber0;
            this.comparator = comparator0;
            SortedJoinInnerSubscriber[] arr_parallelSortedJoin$SortedJoinInnerSubscriber = new SortedJoinInnerSubscriber[v];
            for(int v1 = 0; v1 < v; ++v1) {
                arr_parallelSortedJoin$SortedJoinInnerSubscriber[v1] = new SortedJoinInnerSubscriber(this, v1);
            }
            this.subscribers = arr_parallelSortedJoin$SortedJoinInnerSubscriber;
            this.lists = new List[v];
            this.indexes = new int[v];
            this.remaining.lazySet(v);
        }

        void Wwwwwwwwww(List list0, int v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        void drain() {
        }

        void innerError(Throwable throwable0) {
            if(this.error.compareAndSet(null, throwable0)) {
                this.drain();
                return;
            }
            if(throwable0 != this.error.get()) {
                RxJavaPlugins.onError(throwable0);
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(this.requested, v);
                if(this.remaining.get() == 0) {
                    this.drain();
                }
            }
        }
    }

    final Comparator comparator;
    final ParallelFlowable nmN;

    public ParallelSortedJoin(ParallelFlowable parallelFlowable0, Comparator comparator0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

