package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class UnicastSubject extends Subject {
    final class UnicastQueueDisposable extends BasicIntQueueDisposable {
        private static final long serialVersionUID;

        UnicastQueueDisposable(UnicastSubject unicastSubject0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if(!UnicastSubject.this.disposed) {
                UnicastSubject.this.disposed = true;
                UnicastSubject.this.doTerminate();
                UnicastSubject.this.npE.lazySet(null);
                if(UnicastSubject.this.nqg.getAndIncrement() == 0) {
                    UnicastSubject.this.npE.lazySet(null);
                    UnicastSubject.this.queue.clear();
                }
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return UnicastSubject.this.queue.poll();
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final boolean delayError;
    volatile boolean disposed;
    volatile boolean done;
    boolean enableOperatorFusion;
    Throwable error;
    final AtomicReference npE;
    final BasicIntQueueDisposable nqg;
    final AtomicReference onTerminate;
    final AtomicBoolean once;
    final SpscLinkedArrayQueue queue;

    UnicastSubject(int v, Runnable runnable0) {
    }

    UnicastSubject(int v, Runnable runnable0, boolean z) {
    }

    UnicastSubject(int v, boolean z) {
    }

    public static UnicastSubject WF(int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
        SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
        int v = this.delayError ^ 1;
        int v1 = 1;
        int v2 = 1;
        while(true) {
        label_4:
            if(this.disposed) {
                this.npE.lazySet(null);
                spscLinkedArrayQueue0.clear();
                return;
            }
            boolean z = this.done;
            Object object0 = this.queue.poll();
            int v3 = object0 == null ? 1 : 0;
            if(z) {
                if(v != 0 && v1 != 0) {
                    if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spscLinkedArrayQueue0, observer0)) {
                        return;
                    }
                    v1 = 0;
                }
                if(v3 != 0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwww(observer0);
                    return;
                }
            }
            if(v3 != 0) {
                v2 = this.nqg.addAndGet(-v2);
                if(v2 != 0) {
                    goto label_4;
                }
                return;
            }
            observer0.onNext(object0);
        }
    }

    public static UnicastSubject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0) {
    }

    public static UnicastSubject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0, boolean z) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleQueue simpleQueue0, Observer observer0) {
    }

    void doTerminate() {
        Runnable runnable0 = (Runnable)this.onTerminate.get();
        if(runnable0 != null && (this.onTerminate.compareAndSet(runnable0, null))) {
            runnable0.run();
        }
    }

    void drain() {
    }

    public static UnicastSubject ekZ() {
    }

    @Override  // io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
        ObjectHelper.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(!this.done && !this.disposed) {
            this.error = throwable0;
            this.done = true;
            this.doTerminate();
            this.drain();
            return;
        }
        RxJavaPlugins.onError(throwable0);
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }

    public static UnicastSubject xd(boolean z) {
    }
}

