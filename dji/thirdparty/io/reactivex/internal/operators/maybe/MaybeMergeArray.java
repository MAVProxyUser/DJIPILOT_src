package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class MaybeMergeArray extends Flowable {
    static final class ClqSimpleQueue extends ConcurrentLinkedQueue implements SimpleQueueWithConsumerIndex {
        int consumerIndex;
        final AtomicInteger producerIndex;
        private static final long serialVersionUID;

        ClqSimpleQueue() {
            this.producerIndex = new AtomicInteger();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int consumerIndex() {
            return this.consumerIndex;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public void drop() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0, Object object1) {
            throw new UnsupportedOperationException();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public Object poll() {
            Object object0 = super.poll();
            if(object0 != null) {
                ++this.consumerIndex;
            }
            return object0;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int producerIndex() {
        }
    }

    static final class MergeMaybeObserver extends BasicIntQueueSubscription implements MaybeObserver {
        final Subscriber actual;
        volatile boolean cancelled;
        long consumed;
        final AtomicThrowable error;
        boolean outputFused;
        final SimpleQueueWithConsumerIndex queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        final int sourceCount;

        MergeMaybeObserver(Subscriber subscriber0, int v, SimpleQueueWithConsumerIndex maybeMergeArray$SimpleQueueWithConsumerIndex0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.set.dispose();
                if(this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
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
        }

        void drainNormal() {
        }

        boolean isCancelled() {
            return this.cancelled;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
            this.queue.offer(NotificationLite.COMPLETE);
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    static final class MpscFillOnceSimpleQueue extends AtomicReferenceArray implements SimpleQueueWithConsumerIndex {
        int consumerIndex;
        final AtomicInteger producerIndex;
        private static final long serialVersionUID;

        MpscFillOnceSimpleQueue(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            while(this.poll() != null && !this.isEmpty()) {
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int consumerIndex() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public void drop() {
            int v = this.consumerIndex;
            this.lazySet(v, null);
            this.consumerIndex = v + 1;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0, Object object1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public Object peek() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public Object poll() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex
        public int producerIndex() {
        }
    }

    interface SimpleQueueWithConsumerIndex extends SimpleQueue {
        int consumerIndex();

        void drop();

        Object peek();

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        Object poll();

        int producerIndex();
    }

    final MaybeSource[] sources;

    public MaybeMergeArray(MaybeSource[] arr_maybeSource) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        MaybeSource[] arr_maybeSource = this.sources;
        MpscFillOnceSimpleQueue maybeMergeArray$MpscFillOnceSimpleQueue0 = arr_maybeSource.length <= MaybeMergeArray.bufferSize() ? new MpscFillOnceSimpleQueue(arr_maybeSource.length) : new ClqSimpleQueue();
        MergeMaybeObserver maybeMergeArray$MergeMaybeObserver0 = new MergeMaybeObserver(subscriber0, arr_maybeSource.length, maybeMergeArray$MpscFillOnceSimpleQueue0);
        subscriber0.onSubscribe(maybeMergeArray$MergeMaybeObserver0);
        AtomicThrowable atomicThrowable0 = maybeMergeArray$MergeMaybeObserver0.error;
        for(int v = 0; v < arr_maybeSource.length; ++v) {
            MaybeSource maybeSource0 = arr_maybeSource[v];
            if((maybeMergeArray$MergeMaybeObserver0.isCancelled()) || atomicThrowable0.get() != null) {
                return;
            }
            maybeSource0.subscribe(maybeMergeArray$MergeMaybeObserver0);
        }
    }
}

