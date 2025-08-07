package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscriber;

public final class MaybeMergeArray extends Flowable {
    static final class ClqSimpleQueue extends ConcurrentLinkedQueue implements SimpleQueueWithConsumerIndex {
        int consumerIndex;
        final AtomicInteger producerIndex;
        private static final long serialVersionUID;

        ClqSimpleQueue() {
            this.producerIndex = new AtomicInteger();
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int consumerIndex() {
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public void drop() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0, Object object1) {
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public Object poll() {
            Object object0 = super.poll();
            if(object0 != null) {
                ++this.consumerIndex;
            }
            return object0;
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int producerIndex() {
            return this.producerIndex.get();
        }
    }

    static final class MergeMaybeObserver extends BasicIntQueueSubscription implements MaybeObserver {
        volatile boolean cancelled;
        long consumed;
        final Subscriber downstream;
        final AtomicThrowable error;
        boolean outputFused;
        final SimpleQueueWithConsumerIndex queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        final int sourceCount;

        MergeMaybeObserver(Subscriber subscriber0, int v, SimpleQueueWithConsumerIndex maybeMergeArray$SimpleQueueWithConsumerIndex0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            if(this.outputFused) {
                this.drainFused();
                return;
            }
            this.drainNormal();
        }

        void drainFused() {
            Subscriber subscriber0 = this.downstream;
            SimpleQueueWithConsumerIndex maybeMergeArray$SimpleQueueWithConsumerIndex0 = this.queue;
            int v = 1;
            do {
                if(this.cancelled) {
                    maybeMergeArray$SimpleQueueWithConsumerIndex0.clear();
                    return;
                }
                Throwable throwable0 = (Throwable)this.error.get();
                if(throwable0 != null) {
                    maybeMergeArray$SimpleQueueWithConsumerIndex0.clear();
                    subscriber0.onError(throwable0);
                    return;
                }
                int v1 = maybeMergeArray$SimpleQueueWithConsumerIndex0.producerIndex() == this.sourceCount ? 1 : 0;
                if(!maybeMergeArray$SimpleQueueWithConsumerIndex0.isEmpty()) {
                    subscriber0.onNext(null);
                }
                if(v1 != 0) {
                    subscriber0.onComplete();
                    return;
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }

        void drainNormal() {
        }

        boolean isCancelled() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            this.queue.offer(NotificationLite.COMPLETE);
            this.drain();
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            if(this.error.addThrowable(throwable0)) {
                this.set.dispose();
                this.queue.offer(NotificationLite.COMPLETE);
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            this.set.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    static final class MpscFillOnceSimpleQueue extends AtomicReferenceArray implements SimpleQueueWithConsumerIndex {
        int consumerIndex;
        final AtomicInteger producerIndex;
        private static final long serialVersionUID;

        MpscFillOnceSimpleQueue(int v) {
            super(v);
            this.producerIndex = new AtomicInteger();
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int consumerIndex() {
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public void drop() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0, Object object1) {
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public Object peek() {
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public Object poll() {
        }

        @Override  // io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int producerIndex() {
        }
    }

    interface SimpleQueueWithConsumerIndex extends SimpleQueue {
        int consumerIndex();

        void drop();

        Object peek();

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        Object poll();

        int producerIndex();
    }

    final MaybeSource[] sources;

    public MaybeMergeArray(MaybeSource[] arr_maybeSource) {
        this.sources = arr_maybeSource;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

