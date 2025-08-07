package dji.thirdparty.io.reactivex.processors;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.lang.reflect.Array;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ReplayProcessor extends FlowableProcessor {
    static final class Node extends AtomicReference {
        private static final long serialVersionUID;
        final Object value;

        Node(Object object0) {
            this.value = object0;
        }
    }

    interface ReplayBuffer {
        void add(Object arg1);

        void addFinal(Object arg1);

        Object get();

        Object getValue();

        Object[] getValues(Object[] arg1);

        void replay(ReplaySubscription arg1);

        int size();
    }

    static final class ReplaySubscription extends AtomicInteger implements Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        Object index;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final ReplayProcessor state;

        ReplaySubscription(Subscriber subscriber0, ReplayProcessor replayProcessor0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class SizeAndTimeBoundReplayBuffer extends AtomicReference implements ReplayBuffer {
        volatile boolean done;
        volatile TimedNode head;
        final long maxAge;
        final int maxSize;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        int size;
        TimedNode tail;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void add(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object getValue() {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void replay(ReplaySubscription replayProcessor$ReplaySubscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public int size() {
        }

        void trim() {
        }

        void trimFinal() {
            long v = this.scheduler.now(this.unit) - this.maxAge;
            for(TimedNode replayProcessor$TimedNode0 = this.head; true; replayProcessor$TimedNode0 = replayProcessor$TimedNode1) {
                TimedNode replayProcessor$TimedNode1 = (TimedNode)replayProcessor$TimedNode0.get();
                if(replayProcessor$TimedNode1.get() == null) {
                    this.head = replayProcessor$TimedNode0;
                    return;
                }
                if(replayProcessor$TimedNode1.time > v) {
                    this.head = replayProcessor$TimedNode0;
                    return;
                }
            }
        }
    }

    static final class SizeBoundReplayBuffer extends AtomicReference implements ReplayBuffer {
        volatile boolean done;
        volatile Node head;
        final int maxSize;
        private static final long serialVersionUID;
        int size;
        Node tail;

        SizeBoundReplayBuffer(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void add(Object object0) {
            Node replayProcessor$Node0 = new Node(object0);
            Node replayProcessor$Node1 = this.tail;
            this.tail = replayProcessor$Node0;
            ++this.size;
            replayProcessor$Node1.set(replayProcessor$Node0);
            this.trim();
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void addFinal(Object object0) {
            this.lazySet(object0);
            Node replayProcessor$Node0 = new Node(object0);
            Node replayProcessor$Node1 = this.tail;
            this.tail = replayProcessor$Node0;
            ++this.size;
            replayProcessor$Node1.set(replayProcessor$Node0);
            this.done = true;
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object getValue() {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void replay(ReplaySubscription replayProcessor$ReplaySubscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public int size() {
        }

        void trim() {
            int v = this.size;
            if(v > this.maxSize) {
                this.size = v - 1;
                this.head = (Node)this.head.get();
            }
        }
    }

    static final class TimedNode extends AtomicReference {
        private static final long serialVersionUID;
        final long time;
        final Object value;

        TimedNode(Object object0, long v) {
        }
    }

    static final class UnboundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        final List buffer;
        volatile boolean done;
        private static final long serialVersionUID;
        volatile int size;

        UnboundedReplayBuffer(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void add(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object getValue() {
            int v = this.size;
            if(v != 0) {
                List list0 = this.buffer;
                Object object0 = list0.get(v - 1);
                if(!NotificationLite.isComplete(object0) && !NotificationLite.isError(object0)) {
                    return object0;
                }
                return v == 1 ? null : list0.get(v - 2);
            }
            return null;
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
            int v = this.size;
            if(v == 0) {
                if(arr_object.length != 0) {
                    arr_object[0] = null;
                }
                return arr_object;
            }
            List list0 = this.buffer;
            Object object0 = list0.get(v - 1);
            if((NotificationLite.isComplete(object0)) || (NotificationLite.isError(object0))) {
                --v;
                if(v == 0) {
                    if(arr_object.length != 0) {
                        arr_object[0] = null;
                    }
                    return arr_object;
                }
            }
            if(arr_object.length < v) {
                arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
            }
            for(int v1 = 0; v1 < v; ++v1) {
                arr_object[v1] = list0.get(v1);
            }
            if(arr_object.length > v) {
                arr_object[v] = null;
            }
            return arr_object;
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void replay(ReplaySubscription replayProcessor$ReplaySubscription0) {
            if(replayProcessor$ReplaySubscription0.getAndIncrement() != 0) {
                return;
            }
            List list0 = this.buffer;
            Subscriber subscriber0 = replayProcessor$ReplaySubscription0.actual;
            Integer integer0 = (Integer)replayProcessor$ReplaySubscription0.index;
            int v = 0;
            if(integer0 == null) {
                replayProcessor$ReplaySubscription0.index = (int)0;
            }
            else {
                v = (int)integer0;
            }
            int v1 = 1;
            do {
            label_11:
                if(replayProcessor$ReplaySubscription0.cancelled) {
                    replayProcessor$ReplaySubscription0.index = null;
                    return;
                }
                int v2 = this.size;
                long v3 = replayProcessor$ReplaySubscription0.requested.get();
                long v4 = 0L;
                while(v2 != v) {
                    if(replayProcessor$ReplaySubscription0.cancelled) {
                        replayProcessor$ReplaySubscription0.index = null;
                        return;
                    }
                    Object object0 = list0.get(v);
                    if((this.done) && v + 1 == v2) {
                        v2 = this.size;
                        if(v + 1 == v2) {
                            if(NotificationLite.isComplete(object0)) {
                                subscriber0.onComplete();
                            }
                            else {
                                subscriber0.onError(NotificationLite.getError(object0));
                            }
                            replayProcessor$ReplaySubscription0.index = null;
                            replayProcessor$ReplaySubscription0.cancelled = true;
                            return;
                        }
                    }
                    if(v3 == 0L) {
                        v3 = replayProcessor$ReplaySubscription0.requested.get() + v4;
                        if(v3 == 0L) {
                            break;
                        }
                    }
                    subscriber0.onNext(object0);
                    --v3;
                    --v4;
                    ++v;
                }
                if(v4 != 0L && replayProcessor$ReplaySubscription0.requested.get() != 0x7FFFFFFFFFFFFFFFL) {
                    v3 = replayProcessor$ReplaySubscription0.requested.addAndGet(v4);
                }
                if(v != this.size && v3 != 0L) {
                    goto label_11;
                }
                replayProcessor$ReplaySubscription0.index = v;
                v1 = replayProcessor$ReplaySubscription0.addAndGet(-v1);
            }
            while(v1 != 0);
        }

        @Override  // dji.thirdparty.io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public int size() {
        }
    }

    static final ReplaySubscription[] EMPTY;
    private static final Object[] EMPTY_ARRAY;
    static final ReplaySubscription[] TERMINATED;
    final ReplayBuffer buffer;
    boolean done;
    final AtomicReference subscribers;

    static {
    }

    ReplayProcessor(ReplayBuffer replayProcessor$ReplayBuffer0) {
    }

    boolean add(ReplaySubscription replayProcessor$ReplaySubscription0) {
    }

    public static ReplayProcessor create() {
    }

    public static ReplayProcessor create(int v) {
    }

    static ReplayProcessor createUnbounded() {
    }

    public static ReplayProcessor createWithSize(int v) {
    }

    public static ReplayProcessor createWithTime(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ReplayProcessor createWithTimeAndSize(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
        return this.buffer.getValues(arr_object);
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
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
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if(this.done) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        this.done = true;
        Object object0 = NotificationLite.error(throwable0);
        ReplayBuffer replayProcessor$ReplayBuffer0 = this.buffer;
        replayProcessor$ReplayBuffer0.addFinal(object0);
        ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplaySubscription[])this.subscribers.getAndSet(ReplayProcessor.TERMINATED);
        for(int v = 0; v < arr_replayProcessor$ReplaySubscription.length; ++v) {
            replayProcessor$ReplayBuffer0.replay(arr_replayProcessor$ReplaySubscription[v]);
        }
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    void remove(ReplaySubscription replayProcessor$ReplaySubscription0) {
        ReplaySubscription[] arr_replayProcessor$ReplaySubscription1;
        do {
            ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplaySubscription[])this.subscribers.get();
            if(arr_replayProcessor$ReplaySubscription == ReplayProcessor.TERMINATED || arr_replayProcessor$ReplaySubscription == ReplayProcessor.EMPTY) {
                return;
            }
            int v = -1;
            for(int v1 = 0; v1 < arr_replayProcessor$ReplaySubscription.length; ++v1) {
                if(arr_replayProcessor$ReplaySubscription[v1] == replayProcessor$ReplaySubscription0) {
                    v = v1;
                    break;
                }
            }
            if(v < 0) {
                return;
            }
            if(arr_replayProcessor$ReplaySubscription.length == 1) {
                arr_replayProcessor$ReplaySubscription1 = ReplayProcessor.EMPTY;
            }
            else {
                ReplaySubscription[] arr_replayProcessor$ReplaySubscription2 = new ReplaySubscription[arr_replayProcessor$ReplaySubscription.length - 1];
                System.arraycopy(arr_replayProcessor$ReplaySubscription, 0, arr_replayProcessor$ReplaySubscription2, 0, v);
                System.arraycopy(arr_replayProcessor$ReplaySubscription, v + 1, arr_replayProcessor$ReplaySubscription2, v, arr_replayProcessor$ReplaySubscription.length - v - 1);
                arr_replayProcessor$ReplaySubscription1 = arr_replayProcessor$ReplaySubscription2;
            }
        }
        while(!this.subscribers.compareAndSet(arr_replayProcessor$ReplaySubscription, arr_replayProcessor$ReplaySubscription1));
    }

    int size() {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }

    int subscriberCount() {
    }
}

