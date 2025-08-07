package io.reactivex.processors;

import io.reactivex.Scheduler;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ReplayProcessor extends FlowableProcessor {
    static final class Node extends AtomicReference {
        private static final long serialVersionUID;
        final Object value;

        Node(Object object0) {
            this.value = object0;
        }
    }

    interface ReplayBuffer {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplaySubscription arg1);

        void complete();

        void eja();

        void error(Throwable arg1);

        Throwable getError();

        Object getValue();

        Object[] getValues(Object[] arg1);

        boolean isDone();

        void next(Object arg1);

        int size();
    }

    static final class ReplaySubscription extends AtomicInteger implements Subscription {
        volatile boolean cancelled;
        final Subscriber downstream;
        long emitted;
        Object index;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final ReplayProcessor state;

        ReplaySubscription(Subscriber subscriber0, ReplayProcessor replayProcessor0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class SizeAndTimeBoundReplayBuffer implements ReplayBuffer {
        volatile boolean done;
        Throwable error;
        final long maxAge;
        final int maxSize;
        TimedNode npA;
        volatile TimedNode npz;
        final Scheduler scheduler;
        int size;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplaySubscription replayProcessor$ReplaySubscription0) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimedNode replayProcessor$TimedNode0) {
            int v;
            for(v = 0; v != 0x7FFFFFFF; ++v) {
                replayProcessor$TimedNode0 = (TimedNode)replayProcessor$TimedNode0.get();
                if(replayProcessor$TimedNode0 == null) {
                    return v;
                }
            }
            return v;
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void complete() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void eja() {
        }

        TimedNode ekI() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void error(Throwable throwable0) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Throwable getError() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object getValue() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public boolean isDone() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void next(Object object0) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public int size() {
        }

        void trim() {
        }

        void trimFinal() {
        }
    }

    static final class SizeBoundReplayBuffer implements ReplayBuffer {
        volatile boolean done;
        Throwable error;
        final int maxSize;
        volatile Node npB;
        Node npC;
        int size;

        SizeBoundReplayBuffer(int v) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplaySubscription replayProcessor$ReplaySubscription0) {
            if(replayProcessor$ReplaySubscription0.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber0 = replayProcessor$ReplaySubscription0.downstream;
            Node replayProcessor$Node0 = (Node)replayProcessor$ReplaySubscription0.index;
            if(replayProcessor$Node0 == null) {
                replayProcessor$Node0 = this.npB;
            }
            long v = replayProcessor$ReplaySubscription0.emitted;
            int v1 = 1;
            do {
                long v2 = replayProcessor$ReplaySubscription0.requested.get();
                while(true) {
                    int v3 = Long.compare(v, v2);
                    if(v3 == 0) {
                        break;
                    }
                    if(replayProcessor$ReplaySubscription0.cancelled) {
                        replayProcessor$ReplaySubscription0.index = null;
                        return;
                    }
                    boolean z = this.done;
                    Node replayProcessor$Node1 = (Node)replayProcessor$Node0.get();
                    int v4 = replayProcessor$Node1 == null ? 1 : 0;
                    if((z) && v4 != 0) {
                        replayProcessor$ReplaySubscription0.index = null;
                        replayProcessor$ReplaySubscription0.cancelled = true;
                        Throwable throwable0 = this.error;
                        if(throwable0 == null) {
                            subscriber0.onComplete();
                            return;
                        }
                        subscriber0.onError(throwable0);
                        return;
                    }
                    if(v4 != 0) {
                        break;
                    }
                    subscriber0.onNext(replayProcessor$Node1.value);
                    ++v;
                    replayProcessor$Node0 = replayProcessor$Node1;
                }
                if(v3 == 0) {
                    if(replayProcessor$ReplaySubscription0.cancelled) {
                        replayProcessor$ReplaySubscription0.index = null;
                        return;
                    }
                    if((this.done) && replayProcessor$Node0.get() == null) {
                        replayProcessor$ReplaySubscription0.index = null;
                        replayProcessor$ReplaySubscription0.cancelled = true;
                        Throwable throwable1 = this.error;
                        if(throwable1 == null) {
                            subscriber0.onComplete();
                            return;
                        }
                        subscriber0.onError(throwable1);
                        return;
                    }
                }
                replayProcessor$ReplaySubscription0.index = replayProcessor$Node0;
                replayProcessor$ReplaySubscription0.emitted = v;
                v1 = replayProcessor$ReplaySubscription0.addAndGet(-v1);
            }
            while(v1 != 0);
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void complete() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void eja() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void error(Throwable throwable0) {
            this.error = throwable0;
            this.eja();
            this.done = true;
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Throwable getError() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object getValue() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public boolean isDone() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void next(Object object0) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public int size() {
        }

        void trim() {
            int v = this.size;
            if(v > this.maxSize) {
                this.size = v - 1;
                this.npB = (Node)this.npB.get();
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

    static final class UnboundedReplayBuffer implements ReplayBuffer {
        final List buffer;
        volatile boolean done;
        Throwable error;
        volatile int size;

        UnboundedReplayBuffer(int v) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplaySubscription replayProcessor$ReplaySubscription0) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void complete() {
            this.done = true;
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void eja() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void error(Throwable throwable0) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Throwable getError() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object getValue() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public boolean isDone() {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public void next(Object object0) {
        }

        @Override  // io.reactivex.processors.ReplayProcessor$ReplayBuffer
        public int size() {
        }
    }

    private static final Object[] EMPTY_ARRAY;
    boolean done;
    final ReplayBuffer npw;
    static final ReplaySubscription[] npx;
    static final ReplaySubscription[] npy;
    final AtomicReference subscribers;

    static {
    }

    ReplayProcessor(ReplayBuffer replayProcessor$ReplayBuffer0) {
    }

    public static ReplayProcessor Kkkkkkkkkkkkkkkkkkkkkkkkkk(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ReplayProcessor WA(int v) {
    }

    public static ReplayProcessor WB(int v) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static ReplayProcessor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplaySubscription replayProcessor$ReplaySubscription0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplaySubscription replayProcessor$ReplaySubscription0) {
        do {
            ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplaySubscription[])this.subscribers.get();
            if(arr_replayProcessor$ReplaySubscription == ReplayProcessor.npy) {
                return false;
            }
            ReplaySubscription[] arr_replayProcessor$ReplaySubscription1 = new ReplaySubscription[arr_replayProcessor$ReplaySubscription.length + 1];
            System.arraycopy(arr_replayProcessor$ReplaySubscription, 0, arr_replayProcessor$ReplaySubscription1, 0, arr_replayProcessor$ReplaySubscription.length);
            arr_replayProcessor$ReplaySubscription1[arr_replayProcessor$ReplaySubscription.length] = replayProcessor$ReplaySubscription0;
        }
        while(!this.subscribers.compareAndSet(arr_replayProcessor$ReplaySubscription, arr_replayProcessor$ReplaySubscription1));
        return true;
    }

    public static ReplayProcessor ekF() {
    }

    static ReplayProcessor ekG() {
    }

    public void ekH() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
        return this.npw.isDone() ? this.npw.getError() : null;
    }

    public Object getValue() {
        return this.npw.getValue();
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
        return ((ReplaySubscription[])this.subscribers.get()).length != 0;
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
        return (this.npw.isDone()) && this.npw.getError() != null;
    }

    public boolean hasValue() {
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

    @Override  // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    int size() {
    }

    int subscriberCount() {
    }
}

