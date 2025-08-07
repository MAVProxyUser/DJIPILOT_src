package dji.thirdparty.io.reactivex.subjects;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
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
        void add(Object arg1);

        void addFinal(Object arg1);

        boolean compareAndSet(Object arg1, Object arg2);

        Object get();

        Object getValue();

        Object[] getValues(Object[] arg1);

        void replay(ReplayDisposable arg1);

        int size();
    }

    static final class ReplayDisposable extends AtomicInteger implements Disposable {
        final Observer actual;
        volatile boolean cancelled;
        Object index;
        private static final long serialVersionUID;
        final ReplaySubject state;

        ReplayDisposable(Observer observer0, ReplaySubject replaySubject0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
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

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void add(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object getValue() {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
            TimedNode replaySubject$TimedNode0 = this.head;
            int v = this.size();
            if(v != 0) {
                if(arr_object.length < v) {
                    arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
                }
                for(int v1 = 0; v1 != v; ++v1) {
                    replaySubject$TimedNode0 = (TimedNode)replaySubject$TimedNode0.get();
                    arr_object[v1] = replaySubject$TimedNode0.value;
                }
                if(arr_object.length > v) {
                    arr_object[v] = null;
                }
            }
            else if(arr_object.length != 0) {
                arr_object[0] = null;
                return arr_object;
            }
            return arr_object;
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void replay(ReplayDisposable replaySubject$ReplayDisposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public int size() {
            TimedNode replaySubject$TimedNode0 = this.head;
            int v = 0;
            while(v != 0x7FFFFFFF) {
                TimedNode replaySubject$TimedNode1 = (TimedNode)replaySubject$TimedNode0.get();
                if(replaySubject$TimedNode1 == null) {
                    return !NotificationLite.isComplete(replaySubject$TimedNode0.value) && !NotificationLite.isError(replaySubject$TimedNode0.value) ? v : v - 1;
                }
                ++v;
                replaySubject$TimedNode0 = replaySubject$TimedNode1;
            }
            return 0x7FFFFFFF;
        }

        void trim() {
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
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void add(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object getValue() {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void replay(ReplayDisposable replaySubject$ReplayDisposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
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
        }
    }

    static final class UnboundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        final List buffer;
        volatile boolean done;
        private static final long serialVersionUID;
        volatile int size;

        UnboundedReplayBuffer(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void add(Object object0) {
            this.buffer.add(object0);
            ++this.size;
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void addFinal(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object getValue() {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public Object[] getValues(Object[] arr_object) {
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public void replay(ReplayDisposable replaySubject$ReplayDisposable0) {
            if(replaySubject$ReplayDisposable0.getAndIncrement() != 0) {
                return;
            }
            List list0 = this.buffer;
            Observer observer0 = replaySubject$ReplayDisposable0.actual;
            Integer integer0 = (Integer)replaySubject$ReplayDisposable0.index;
            int v = 0;
            if(integer0 == null) {
                replaySubject$ReplayDisposable0.index = (int)0;
            }
            else {
                v = (int)integer0;
            }
            int v1 = 1;
            do {
            label_11:
                if(replaySubject$ReplayDisposable0.cancelled) {
                    replaySubject$ReplayDisposable0.index = null;
                    return;
                }
                int v2 = this.size;
                while(v2 != v) {
                    if(replaySubject$ReplayDisposable0.cancelled) {
                        replaySubject$ReplayDisposable0.index = null;
                        return;
                    }
                    Object object0 = list0.get(v);
                    if((this.done) && v + 1 == v2) {
                        v2 = this.size;
                        if(v + 1 == v2) {
                            if(NotificationLite.isComplete(object0)) {
                                observer0.onComplete();
                            }
                            else {
                                observer0.onError(NotificationLite.getError(object0));
                            }
                            replaySubject$ReplayDisposable0.index = null;
                            replaySubject$ReplayDisposable0.cancelled = true;
                            return;
                        }
                    }
                    observer0.onNext(object0);
                    ++v;
                }
                if(v != this.size) {
                    goto label_11;
                }
                replaySubject$ReplayDisposable0.index = v;
                v1 = replaySubject$ReplayDisposable0.addAndGet(-v1);
            }
            while(v1 != 0);
        }

        @Override  // dji.thirdparty.io.reactivex.subjects.ReplaySubject$ReplayBuffer
        public int size() {
        }
    }

    static final ReplayDisposable[] EMPTY;
    private static final Object[] EMPTY_ARRAY;
    static final ReplayDisposable[] TERMINATED;
    final ReplayBuffer buffer;
    boolean done;
    final AtomicReference observers;

    static {
    }

    ReplaySubject(ReplayBuffer replaySubject$ReplayBuffer0) {
    }

    boolean add(ReplayDisposable replaySubject$ReplayDisposable0) {
        do {
            ReplayDisposable[] arr_replaySubject$ReplayDisposable = (ReplayDisposable[])this.observers.get();
            if(arr_replaySubject$ReplayDisposable == ReplaySubject.TERMINATED) {
                return false;
            }
            ReplayDisposable[] arr_replaySubject$ReplayDisposable1 = new ReplayDisposable[arr_replaySubject$ReplayDisposable.length + 1];
            System.arraycopy(arr_replaySubject$ReplayDisposable, 0, arr_replaySubject$ReplayDisposable1, 0, arr_replaySubject$ReplayDisposable.length);
            arr_replaySubject$ReplayDisposable1[arr_replaySubject$ReplayDisposable.length] = replaySubject$ReplayDisposable0;
        }
        while(!this.observers.compareAndSet(arr_replaySubject$ReplayDisposable, arr_replaySubject$ReplayDisposable1));
        return true;
    }

    public static ReplaySubject create() {
    }

    public static ReplaySubject create(int v) {
    }

    static ReplaySubject createUnbounded() {
    }

    public static ReplaySubject createWithSize(int v) {
        return new ReplaySubject(new SizeBoundReplayBuffer(v));
    }

    public static ReplaySubject createWithTime(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ReplaySubject createWithTimeAndSize(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
        return this.buffer.getValues(arr_object);
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasComplete() {
        return NotificationLite.isComplete(this.buffer.get());
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
        return this.buffer.size() != 0;
    }

    int observerCount() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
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
        ReplayBuffer replaySubject$ReplayBuffer0 = this.buffer;
        replaySubject$ReplayBuffer0.addFinal(object0);
        ReplayDisposable[] arr_replaySubject$ReplayDisposable = this.terminate(object0);
        for(int v = 0; v < arr_replaySubject$ReplayDisposable.length; ++v) {
            replaySubject$ReplayBuffer0.replay(arr_replaySubject$ReplayDisposable[v]);
        }
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
        if(object0 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        if(this.done) {
            return;
        }
        ReplayBuffer replaySubject$ReplayBuffer0 = this.buffer;
        replaySubject$ReplayBuffer0.add(object0);
        ReplayDisposable[] arr_replaySubject$ReplayDisposable = (ReplayDisposable[])this.observers.get();
        for(int v = 0; v < arr_replaySubject$ReplayDisposable.length; ++v) {
            replaySubject$ReplayBuffer0.replay(arr_replaySubject$ReplayDisposable[v]);
        }
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    void remove(ReplayDisposable replaySubject$ReplayDisposable0) {
    }

    int size() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }

    ReplayDisposable[] terminate(Object object0) {
    }
}

