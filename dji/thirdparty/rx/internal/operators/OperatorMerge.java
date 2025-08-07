package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.MissingBackpressureException;
import dji.thirdparty.rx.exceptions.OnErrorThrowable;
import dji.thirdparty.rx.internal.util.RxRingBuffer;
import dji.thirdparty.rx.internal.util.atomic.SpscAtomicArrayQueue;
import dji.thirdparty.rx.internal.util.atomic.SpscExactAtomicArrayQueue;
import dji.thirdparty.rx.internal.util.atomic.SpscUnboundedAtomicArrayQueue;
import dji.thirdparty.rx.internal.util.unsafe.Pow2;
import dji.thirdparty.rx.internal.util.unsafe.SpscArrayQueue;
import dji.thirdparty.rx.internal.util.unsafe.UnsafeAccess;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorMerge implements Operator {
    static final class HolderDelayErrors {
        static final OperatorMerge INSTANCE;

        static {
        }
    }

    static final class HolderNoDelay {
        static final OperatorMerge INSTANCE;

        static {
        }
    }

    static final class InnerSubscriber extends Subscriber {
        volatile boolean done;
        final long id;
        static final int limit;
        int outstanding;
        final MergeSubscriber parent;
        volatile RxRingBuffer queue;

        static {
        }

        public InnerSubscriber(MergeSubscriber operatorMerge$MergeSubscriber0, long v) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void onStart() {
        }

        public void requestMore(long v) {
            int v1 = this.outstanding - ((int)v);
            if(v1 > InnerSubscriber.limit) {
                this.outstanding = v1;
                return;
            }
            this.outstanding = RxRingBuffer.SIZE;
            int v2 = RxRingBuffer.SIZE - v1;
            if(v2 > 0) {
                this.request(((long)v2));
            }
        }
    }

    static final class MergeProducer extends AtomicLong implements Producer {
        private static final long serialVersionUID;
        final MergeSubscriber subscriber;

        public MergeProducer(MergeSubscriber operatorMerge$MergeSubscriber0) {
            this.subscriber = operatorMerge$MergeSubscriber0;
        }

        public long produced(int v) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
            int v1 = Long.compare(v, 0L);
            if(v1 > 0) {
                if(this.get() == 0x7FFFFFFFFFFFFFFFL) {
                    return;
                }
                BackpressureUtils.getAndAddRequest(this, v);
                this.subscriber.emit();
                return;
            }
            if(v1 >= 0) {
                return;
            }
            throw new IllegalArgumentException("n >= 0 required");
        }
    }

    static final class MergeSubscriber extends Subscriber {
        static final InnerSubscriber[] EMPTY;
        final Subscriber child;
        final boolean delayErrors;
        volatile boolean done;
        boolean emitting;
        volatile ConcurrentLinkedQueue errors;
        final Object innerGuard;
        volatile InnerSubscriber[] innerSubscribers;
        long lastId;
        int lastIndex;
        final int maxConcurrent;
        boolean missed;
        final NotificationLite nl;
        MergeProducer producer;
        volatile Queue queue;
        int scalarEmissionCount;
        final int scalarEmissionLimit;
        volatile CompositeSubscription subscriptions;
        long uniqueId;

        static {
        }

        public MergeSubscriber(Subscriber subscriber0, boolean z, int v) {
        }

        void addInner(InnerSubscriber operatorMerge$InnerSubscriber0) {
            this.getOrCreateComposite().add(operatorMerge$InnerSubscriber0);
            Object object0 = this.innerGuard;
            synchronized(object0) {
                InnerSubscriber[] arr_operatorMerge$InnerSubscriber = this.innerSubscribers;
                InnerSubscriber[] arr_operatorMerge$InnerSubscriber1 = new InnerSubscriber[arr_operatorMerge$InnerSubscriber.length + 1];
                System.arraycopy(arr_operatorMerge$InnerSubscriber, 0, arr_operatorMerge$InnerSubscriber1, 0, arr_operatorMerge$InnerSubscriber.length);
                arr_operatorMerge$InnerSubscriber1[arr_operatorMerge$InnerSubscriber.length] = operatorMerge$InnerSubscriber0;
                this.innerSubscribers = arr_operatorMerge$InnerSubscriber1;
                return;
            }
        }

        boolean checkTerminate() {
            if(this.child.isUnsubscribed()) {
                return true;
            }
            if(!this.delayErrors && this.errors != null && !this.errors.isEmpty()) {
                try {
                    this.reportError();
                }
                catch(Throwable throwable0) {
                    this.unsubscribe();
                    throw throwable0;
                }
                this.unsubscribe();
                return true;
            }
            return false;
        }

        void emit() {
        }

        void emitLoop() {
        }

        protected void emitScalar(InnerSubscriber operatorMerge$InnerSubscriber0, Object object0, long v) {
        }

        protected void emitScalar(Object object0, long v) {
        }

        CompositeSubscription getOrCreateComposite() {
        }

        Queue getOrCreateErrorQueue() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Observable observable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        protected void queueScalar(InnerSubscriber operatorMerge$InnerSubscriber0, Object object0) {
        }

        protected void queueScalar(Object object0) {
            SpscExactAtomicArrayQueue spscExactAtomicArrayQueue0;
            Queue queue0 = this.queue;
            if(queue0 == null) {
                int v = this.maxConcurrent;
                if(v == 0x7FFFFFFF) {
                    queue0 = new SpscUnboundedAtomicArrayQueue(RxRingBuffer.SIZE);
                }
                else {
                    if(!Pow2.isPowerOfTwo(v)) {
                        spscExactAtomicArrayQueue0 = new SpscExactAtomicArrayQueue(v);
                    }
                    else if(UnsafeAccess.isUnsafeAvailable()) {
                        spscExactAtomicArrayQueue0 = new SpscArrayQueue(v);
                    }
                    else {
                        spscExactAtomicArrayQueue0 = new SpscAtomicArrayQueue(v);
                    }
                    queue0 = spscExactAtomicArrayQueue0;
                }
                this.queue = queue0;
            }
            if(!queue0.offer(this.nl.next(object0))) {
                this.unsubscribe();
                this.onError(OnErrorThrowable.addValueAsLastCause(new MissingBackpressureException(), object0));
                return;
            }
            this.emit();
        }

        void removeInner(InnerSubscriber operatorMerge$InnerSubscriber0) {
        }

        private void reportError() {
        }

        public void requestMore(long v) {
        }

        void tryEmit(InnerSubscriber operatorMerge$InnerSubscriber0, Object object0) {
        }

        void tryEmit(Object object0) {
        }
    }

    final boolean delayErrors;
    final int maxConcurrent;

    OperatorMerge(boolean z, int v) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }

    public static OperatorMerge instance(boolean z) {
    }

    public static OperatorMerge instance(boolean z, int v) {
    }
}

