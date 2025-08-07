package dji.thirdparty.io.reactivex.subjects;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.observers.BasicIntQueueDisposable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class UnicastSubject extends Subject {
    final class UnicastQueueDisposable extends BasicIntQueueDisposable {
        private static final long serialVersionUID;

        UnicastQueueDisposable(UnicastSubject unicastSubject0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return UnicastSubject.this.queue.poll();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final AtomicReference actual;
    volatile boolean disposed;
    volatile boolean done;
    boolean enableOperatorFusion;
    Throwable error;
    final AtomicReference onTerminate;
    final AtomicBoolean once;
    final SpscLinkedArrayQueue queue;
    final BasicIntQueueDisposable wip;

    UnicastSubject(int v) {
    }

    UnicastSubject(int v, Runnable runnable0) {
    }

    public static UnicastSubject create() {
    }

    public static UnicastSubject create(int v) {
    }

    public static UnicastSubject create(int v, Runnable runnable0) {
    }

    void doTerminate() {
    }

    void drain() {
        if(this.wip.getAndIncrement() != 0) {
            return;
        }
        Observer observer0 = (Observer)this.actual.get();
        int v = 1;
        while(true) {
            if(observer0 != null) {
                if(this.enableOperatorFusion) {
                    this.drainFused(observer0);
                    return;
                }
                this.drainNormal(observer0);
                return;
            }
            v = this.wip.addAndGet(-v);
            if(v == 0) {
                return;
            }
            observer0 = (Observer)this.actual.get();
        }
    }

    void drainFused(Observer observer0) {
    }

    void drainNormal(Observer observer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public Throwable getThrowable() {
        return this.done ? this.error : null;
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
        if(!this.done && !this.disposed) {
            this.done = true;
            this.doTerminate();
            this.drain();
        }
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

