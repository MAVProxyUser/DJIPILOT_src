package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.FuncN;
import dji.thirdparty.rx.internal.util.RxRingBuffer;
import dji.thirdparty.rx.internal.util.atomic.SpscLinkedArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class OnSubscribeCombineLatest implements OnSubscribe {
    static final class CombinerSubscriber extends Subscriber {
        boolean done;
        final int index;
        final NotificationLite nl;
        final LatestCoordinator parent;

        public CombinerSubscriber(LatestCoordinator onSubscribeCombineLatest$LatestCoordinator0, int v) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            this.parent.combine(this.nl.next(object0), this.index);
        }

        public void requestMore(long v) {
            this.request(v);
        }
    }

    static final class LatestCoordinator extends AtomicInteger implements Producer, Subscription {
        static final Object MISSING;
        int active;
        final Subscriber actual;
        final int bufferSize;
        volatile boolean cancelled;
        final FuncN combiner;
        int complete;
        final int count;
        final boolean delayError;
        volatile boolean done;
        final AtomicReference error;
        final Object[] latest;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CombinerSubscriber[] subscribers;

        static {
        }

        public LatestCoordinator(Subscriber subscriber0, FuncN funcN0, int v, int v1, boolean z) {
        }

        void cancel(Queue queue0) {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, Queue queue0, boolean z2) {
        }

        void combine(Object object0, int v) {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
            int v1 = Long.compare(v, 0L);
            if(v1 >= 0) {
                if(v1 != 0) {
                    BackpressureUtils.getAndAddRequest(this.requested, v);
                    this.drain();
                }
                return;
            }
            throw new IllegalArgumentException("n >= required but it was " + v);
        }

        public void subscribe(Observable[] arr_observable) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    final int bufferSize;
    final FuncN combiner;
    final boolean delayError;
    final Observable[] sources;
    final Iterable sourcesIterable;

    public OnSubscribeCombineLatest(Iterable iterable0, FuncN funcN0) {
        this(null, iterable0, funcN0, RxRingBuffer.SIZE, false);
    }

    public OnSubscribeCombineLatest(Observable[] arr_observable, Iterable iterable0, FuncN funcN0, int v, boolean z) {
        this.sources = arr_observable;
        this.sourcesIterable = iterable0;
        this.combiner = funcN0;
        this.bufferSize = v;
        this.delayError = z;
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

