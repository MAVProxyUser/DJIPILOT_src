package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class BehaviorSubject extends Subject {
    static final class BehaviorDisposable implements Disposable, NonThrowingPredicate {
        volatile boolean cancelled;
        final Observer downstream;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        final BehaviorSubject npT;
        AppendOnlyLinkedArrayList queue;

        BehaviorDisposable(Observer observer0, BehaviorSubject behaviorSubject0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void emitFirst() {
        }

        void emitLoop() {
        }

        void emitNext(Object object0, long v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.internal.util.AppendOnlyLinkedArrayList$NonThrowingPredicate
        public boolean test(Object object0) {
        }
    }

    private static final Object[] EMPTY_ARRAY;
    long index;
    final ReadWriteLock lock;
    static final BehaviorDisposable[] npR;
    static final BehaviorDisposable[] npS;
    final AtomicReference npq;
    final Lock readLock;
    final AtomicReference subscribers;
    final AtomicReference value;
    final Lock writeLock;

    static {
        BehaviorSubject.EMPTY_ARRAY = new Object[0];
        BehaviorSubject.npR = new BehaviorDisposable[0];
        BehaviorSubject.npS = new BehaviorDisposable[0];
    }

    BehaviorSubject() {
        this.lock = new ReentrantReadWriteLock();
        this.readLock = this.lock.readLock();
        this.writeLock = this.lock.writeLock();
        this.subscribers = new AtomicReference(BehaviorSubject.npR);
        this.value = new AtomicReference();
        this.npq = new AtomicReference();
    }

    BehaviorSubject(Object object0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BehaviorDisposable behaviorSubject$BehaviorDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BehaviorDisposable behaviorSubject$BehaviorDisposable0) {
    }

    public static BehaviorSubject ekQ() {
    }

    public static BehaviorSubject fT(Object object0) {
    }

    BehaviorDisposable[] fU(Object object0) {
        BehaviorDisposable[] arr_behaviorSubject$BehaviorDisposable = (BehaviorDisposable[])this.subscribers.getAndSet(BehaviorSubject.npS);
        if(arr_behaviorSubject$BehaviorDisposable != BehaviorSubject.npS) {
            this.setCurrent(object0);
        }
        return arr_behaviorSubject$BehaviorDisposable;
    }

    @Override  // io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasThrowable() {
        return NotificationLite.isError(this.value.get());
    }

    public boolean hasValue() {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    void setCurrent(Object object0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }

    int subscriberCount() {
    }
}

