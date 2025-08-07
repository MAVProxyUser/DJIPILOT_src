package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ReplaySubject extends Subject {
    static final class Node extends AtomicReference {
        private static final long serialVersionUID;
        final Object value;

        Node(Object object0) {
        }
    }

    interface ReplayBuffer {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplayDisposable arg1);

        void add(Object arg1);

        void addFinal(Object arg1);

        boolean compareAndSet(Object arg1, Object arg2);

        void eja();

        Object get();

        Object getValue();

        Object[] getValues(Object[] arg1);

        int size();
    }

    static final class ReplayDisposable extends AtomicInteger implements Disposable {
        volatile boolean cancelled;
        final Observer downstream;
        Object index;
        private static final long serialVersionUID;
        final ReplaySubject state;

        ReplayDisposable(Observer observer0, ReplaySubject replaySubject0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplayDisposable replaySubject$ReplayDisposable0) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimedNode replaySubject$TimedNode0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void add(Object object0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void eja() {
        }

        TimedNode ekW() {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object getValue() {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public int size() {
        }

        void trim() {
            int v = this.size;
            if(v > this.maxSize) {
                this.size = v - 1;
                this.head = (TimedNode)this.head.get();
            }
            long v1 = this.scheduler.now(this.unit) - this.maxAge;
            for(TimedNode replaySubject$TimedNode0 = this.head; true; replaySubject$TimedNode0 = replaySubject$TimedNode1) {
                TimedNode replaySubject$TimedNode1 = (TimedNode)replaySubject$TimedNode0.get();
                if(replaySubject$TimedNode1 == null) {
                    this.head = replaySubject$TimedNode0;
                    return;
                }
                if(replaySubject$TimedNode1.time > v1) {
                    this.head = replaySubject$TimedNode0;
                    return;
                }
            }
        }

        void trimFinal() {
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
            this.maxSize = ObjectHelper.verifyPositive(v, "maxSize");
            Node replaySubject$Node0 = new Node(null);
            this.tail = replaySubject$Node0;
            this.head = replaySubject$Node0;
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplayDisposable replaySubject$ReplayDisposable0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void add(Object object0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void eja() {
            Node replaySubject$Node0 = this.head;
            if(replaySubject$Node0.value != null) {
                Node replaySubject$Node1 = new Node(null);
                replaySubject$Node1.lazySet(replaySubject$Node0.get());
                this.head = replaySubject$Node1;
            }
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object getValue() {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public int size() {
        }

        void trim() {
        }
    }

    static final class TimedNode extends AtomicReference {
        private static final long serialVersionUID;
        final long time;
        final Object value;

        TimedNode(Object object0, long v) {
            this.value = object0;
            this.time = v;
        }
    }

    static final class UnboundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        final List buffer;
        volatile boolean done;
        private static final long serialVersionUID;
        volatile int size;

        UnboundedReplayBuffer(int v) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplayDisposable replaySubject$ReplayDisposable0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void add(Object object0) {
            this.buffer.add(object0);
            ++this.size;
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void eja() {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object getValue() {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public int size() {
            int v = this.size;
            if(v != 0) {
                Object object0 = this.buffer.get(v - 1);
                return (NotificationLite.isComplete(object0)) || (NotificationLite.isError(object0)) ? v - 1 : v;
            }
            return 0;
        }
    }

    private static final Object[] EMPTY_ARRAY;
    boolean done;
    final ReplayBuffer nqa;
    static final ReplayDisposable[] nqb;
    static final ReplayDisposable[] nqc;
    final AtomicReference observers;

    static {
    }

    ReplaySubject(ReplayBuffer replaySubject$ReplayBuffer0) {
    }

    public static ReplaySubject Kkkkkkkkkkkkkkkkkkkkkkkkk(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ReplaySubject WD(int v) {
    }

    public static ReplaySubject WE(int v) {
    }

    public static ReplaySubject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplayDisposable replaySubject$ReplayDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReplayDisposable replaySubject$ReplayDisposable0) {
    }

    public void ekH() {
    }

    public static ReplaySubject ekU() {
    }

    static ReplaySubject ekV() {
    }

    ReplayDisposable[] fV(Object object0) {
    }

    @Override  // io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
        return this.nqa.getValues(arr_object);
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasComplete() {
        return NotificationLite.isComplete(this.nqa.get());
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
    }

    int observerCount() {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
        ObjectHelper.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.done) {
            return;
        }
        ReplayBuffer replaySubject$ReplayBuffer0 = this.nqa;
        replaySubject$ReplayBuffer0.add(object0);
        ReplayDisposable[] arr_replaySubject$ReplayDisposable = (ReplayDisposable[])this.observers.get();
        for(int v = 0; v < arr_replaySubject$ReplayDisposable.length; ++v) {
            replaySubject$ReplayBuffer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_replaySubject$ReplayDisposable[v]);
        }
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    int size() {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        ReplayDisposable replaySubject$ReplayDisposable0 = new ReplayDisposable(observer0, this);
        observer0.onSubscribe(replaySubject$ReplayDisposable0);
        if(!replaySubject$ReplayDisposable0.cancelled) {
            if((this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(replaySubject$ReplayDisposable0)) && (replaySubject$ReplayDisposable0.cancelled)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(replaySubject$ReplayDisposable0);
                return;
            }
            this.nqa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(replaySubject$ReplayDisposable0);
        }
    }
}

