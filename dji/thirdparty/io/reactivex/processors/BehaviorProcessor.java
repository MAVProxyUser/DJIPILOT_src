package dji.thirdparty.io.reactivex.processors;

import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate;
import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class BehaviorProcessor extends FlowableProcessor {
    static final class BehaviorSubscription extends AtomicLong implements NonThrowingPredicate, Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        AppendOnlyLinkedArrayList queue;
        private static final long serialVersionUID;
        final BehaviorProcessor state;

        BehaviorSubscription(Subscriber subscriber0, BehaviorProcessor behaviorProcessor0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void emitFirst() {
        }

        void emitLoop() {
        }

        void emitNext(Object object0, long v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList$NonThrowingPredicate
        public boolean test(Object object0) {
        }
    }

    static final BehaviorSubscription[] EMPTY;
    static final Object[] EMPTY_ARRAY;
    static final BehaviorSubscription[] TERMINATED;
    boolean done;
    long index;
    final ReadWriteLock lock;
    final Lock readLock;
    final AtomicReference subscribers;
    final AtomicReference value;
    final Lock writeLock;

    static {
    }

    BehaviorProcessor() {
        this.value = new AtomicReference();
        this.lock = new ReentrantReadWriteLock();
        this.readLock = this.lock.readLock();
        this.writeLock = this.lock.writeLock();
        this.subscribers = new AtomicReference(BehaviorProcessor.EMPTY);
    }

    BehaviorProcessor(Object object0) {
    }

    boolean add(BehaviorSubscription behaviorProcessor$BehaviorSubscription0) {
    }

    public static BehaviorProcessor create() {
    }

    public static BehaviorProcessor createDefault(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
        return ((BehaviorSubscription[])this.subscribers.get()).length != 0;
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    void remove(BehaviorSubscription behaviorProcessor$BehaviorSubscription0) {
        BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription1;
        do {
            BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorSubscription[])this.subscribers.get();
            if(arr_behaviorProcessor$BehaviorSubscription == BehaviorProcessor.TERMINATED || arr_behaviorProcessor$BehaviorSubscription == BehaviorProcessor.EMPTY) {
                return;
            }
            int v = -1;
            for(int v1 = 0; v1 < arr_behaviorProcessor$BehaviorSubscription.length; ++v1) {
                if(arr_behaviorProcessor$BehaviorSubscription[v1] == behaviorProcessor$BehaviorSubscription0) {
                    v = v1;
                    break;
                }
            }
            if(v < 0) {
                return;
            }
            if(arr_behaviorProcessor$BehaviorSubscription.length == 1) {
                arr_behaviorProcessor$BehaviorSubscription1 = BehaviorProcessor.EMPTY;
            }
            else {
                BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription2 = new BehaviorSubscription[arr_behaviorProcessor$BehaviorSubscription.length - 1];
                System.arraycopy(arr_behaviorProcessor$BehaviorSubscription, 0, arr_behaviorProcessor$BehaviorSubscription2, 0, v);
                System.arraycopy(arr_behaviorProcessor$BehaviorSubscription, v + 1, arr_behaviorProcessor$BehaviorSubscription2, v, arr_behaviorProcessor$BehaviorSubscription.length - v - 1);
                arr_behaviorProcessor$BehaviorSubscription1 = arr_behaviorProcessor$BehaviorSubscription2;
            }
        }
        while(!this.subscribers.compareAndSet(arr_behaviorProcessor$BehaviorSubscription, arr_behaviorProcessor$BehaviorSubscription1));
    }

    void setCurrent(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }

    int subscriberCount() {
        return ((BehaviorSubscription[])this.subscribers.get()).length;
    }

    BehaviorSubscription[] terminate(Object object0) {
    }
}

