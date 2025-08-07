package dji.thirdparty.io.reactivex.subjects;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate;
import dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;

public final class BehaviorSubject extends Subject {
    static final class BehaviorDisposable implements Disposable, NonThrowingPredicate {
        final Observer actual;
        volatile boolean cancelled;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        AppendOnlyLinkedArrayList queue;
        final BehaviorSubject state;

        BehaviorDisposable(Observer observer0, BehaviorSubject behaviorSubject0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.state.remove(this);
            }
        }

        void emitFirst() {
            if(this.cancelled) {
                return;
            }
            synchronized(this) {
                if(this.cancelled) {
                    return;
                }
                if(this.next) {
                    return;
                }
                this.state.readLock.lock();
                this.index = this.state.index;
                Object object0 = this.state.value.get();
                this.state.readLock.unlock();
                this.emitting = object0 != null;
                this.next = true;
            }
            if(object0 != null) {
                if(this.test(object0)) {
                    return;
                }
                this.emitLoop();
            }
        }

        void emitLoop() {
        }

        void emitNext(Object object0, long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.util.AppendOnlyLinkedArrayList$NonThrowingPredicate
        public boolean test(Object object0) {
            return (this.cancelled) || (NotificationLite.accept(object0, this.actual));
        }
    }

    static final BehaviorDisposable[] EMPTY;
    private static final Object[] EMPTY_ARRAY;
    static final BehaviorDisposable[] TERMINATED;
    boolean done;
    long index;
    final ReadWriteLock lock;
    final Lock readLock;
    final AtomicReference subscribers;
    final AtomicReference value;
    final Lock writeLock;

    static {
    }

    BehaviorSubject() {
    }

    BehaviorSubject(Object object0) {
    }

    boolean add(BehaviorDisposable behaviorSubject$BehaviorDisposable0) {
    }

    public static BehaviorSubject create() {
    }

    public static BehaviorSubject createDefault(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasObservers() {
        return ((BehaviorDisposable[])this.subscribers.get()).length != 0;
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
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
        Object object1 = NotificationLite.next(object0);
        this.setCurrent(object1);
        BehaviorDisposable[] arr_behaviorSubject$BehaviorDisposable = (BehaviorDisposable[])this.subscribers.get();
        for(int v = 0; v < arr_behaviorSubject$BehaviorDisposable.length; ++v) {
            arr_behaviorSubject$BehaviorDisposable[v].emitNext(object1, this.index);
        }
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    void remove(BehaviorDisposable behaviorSubject$BehaviorDisposable0) {
    }

    void setCurrent(Object object0) {
        this.writeLock.lock();
        try {
            ++this.index;
            this.value.lazySet(object0);
        }
        catch(Throwable throwable0) {
            this.writeLock.unlock();
            throw throwable0;
        }
        this.writeLock.unlock();
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }

    int subscriberCount() {
    }

    BehaviorDisposable[] terminate(Object object0) {
    }
}

