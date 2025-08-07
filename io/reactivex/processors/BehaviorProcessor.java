package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class BehaviorProcessor extends FlowableProcessor {
    static final class BehaviorSubscription extends AtomicLong implements NonThrowingPredicate, Subscription {
        volatile boolean cancelled;
        final Subscriber downstream;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        AppendOnlyLinkedArrayList queue;
        private static final long serialVersionUID;
        final BehaviorProcessor state;

        BehaviorSubscription(Subscriber subscriber0, BehaviorProcessor behaviorProcessor0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.state.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }

        void emitFirst() {
        }

        void emitLoop() {
            AppendOnlyLinkedArrayList appendOnlyLinkedArrayList0;
            while(true) {
                if(this.cancelled) {
                    return;
                }
                __monitor_enter(this);
                try {
                    appendOnlyLinkedArrayList0 = this.queue;
                    if(appendOnlyLinkedArrayList0 == null) {
                        this.emitting = false;
                        __monitor_exit(this);
                        return;
                    }
                    this.queue = null;
                    __monitor_exit(this);
                }
                catch(Throwable throwable0) {
                    break;
                }
                appendOnlyLinkedArrayList0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
            __monitor_exit(this);
            throw throwable0;
        }

        void emitNext(Object object0, long v) {
        }

        public boolean isFull() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.util.AppendOnlyLinkedArrayList$NonThrowingPredicate
        public boolean test(Object object0) {
        }
    }

    static final Object[] EMPTY_ARRAY;
    long index;
    final ReadWriteLock lock;
    static final BehaviorSubscription[] npo;
    static final BehaviorSubscription[] npp;
    final AtomicReference npq;
    final Lock readLock;
    final AtomicReference subscribers;
    final AtomicReference value;
    final Lock writeLock;

    static {
    }

    BehaviorProcessor() {
    }

    BehaviorProcessor(Object object0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        BehaviorSubscription behaviorProcessor$BehaviorSubscription0 = new BehaviorSubscription(subscriber0, this);
        subscriber0.onSubscribe(behaviorProcessor$BehaviorSubscription0);
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(behaviorProcessor$BehaviorSubscription0)) {
            if(behaviorProcessor$BehaviorSubscription0.cancelled) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(behaviorProcessor$BehaviorSubscription0);
                return;
            }
            behaviorProcessor$BehaviorSubscription0.emitFirst();
            return;
        }
        Throwable throwable0 = (Throwable)this.npq.get();
        if(throwable0 == ExceptionHelper.TERMINATED) {
            subscriber0.onComplete();
            return;
        }
        subscriber0.onError(throwable0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BehaviorSubscription behaviorProcessor$BehaviorSubscription0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BehaviorSubscription behaviorProcessor$BehaviorSubscription0) {
    }

    public static BehaviorProcessor ekA() {
    }

    @CheckReturnValue
    public static BehaviorProcessor fR(Object object0) {
        ObjectHelper.requireNonNull(object0, "defaultValue is null");
        return new BehaviorProcessor(object0);
    }

    BehaviorSubscription[] fS(Object object0) {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    public Object getValue() {
        Object object0 = this.value.get();
        return (NotificationLite.isComplete(object0)) || (NotificationLite.isError(object0)) ? null : NotificationLite.getValue(object0);
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
        return NotificationLite.isComplete(this.value.get());
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
        return NotificationLite.isError(this.value.get());
    }

    public boolean hasValue() {
        Object object0 = this.value.get();
        return object0 != null && !NotificationLite.isComplete(object0) && !NotificationLite.isError(object0);
    }

    public boolean offer(Object object0) {
        if(object0 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorSubscription[])this.subscribers.get();
        for(int v1 = 0; v1 < arr_behaviorProcessor$BehaviorSubscription.length; ++v1) {
            if(arr_behaviorProcessor$BehaviorSubscription[v1].isFull()) {
                return false;
            }
        }
        Object object1 = NotificationLite.next(object0);
        this.setCurrent(object1);
        for(int v = 0; v < arr_behaviorProcessor$BehaviorSubscription.length; ++v) {
            arr_behaviorProcessor$BehaviorSubscription[v].emitNext(object1, this.index);
        }
        return true;
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
        ObjectHelper.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.npq.get() != null) {
            return;
        }
        Object object1 = NotificationLite.next(object0);
        this.setCurrent(object1);
        BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorSubscription[])this.subscribers.get();
        for(int v = 0; v < arr_behaviorProcessor$BehaviorSubscription.length; ++v) {
            arr_behaviorProcessor$BehaviorSubscription[v].emitNext(object1, this.index);
        }
    }

    @Override  // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    void setCurrent(Object object0) {
        this.writeLock.lock();
        ++this.index;
        this.value.lazySet(object0);
        this.writeLock.unlock();
    }

    int subscriberCount() {
        return ((BehaviorSubscription[])this.subscribers.get()).length;
    }
}

