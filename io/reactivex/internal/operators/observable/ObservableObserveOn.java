package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

public final class ObservableObserveOn extends AbstractObservableWithUpstream {
    static final class ObserveOnObserver extends BasicIntQueueDisposable implements Observer, Runnable {
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final Observer downstream;
        Throwable error;
        boolean outputFused;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;
        Disposable upstream;
        final Worker worker;

        ObserveOnObserver(Observer observer0, Worker scheduler$Worker0, boolean z, int v) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Observer observer0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drainFused() {
            int v = 1;
            do {
                if(this.disposed) {
                    return;
                }
                boolean z = this.done;
                Throwable throwable0 = this.error;
                if(!this.delayError && (z) && throwable0 != null) {
                    this.disposed = true;
                    this.downstream.onError(throwable0);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if(z) {
                    this.disposed = true;
                    Throwable throwable1 = this.error;
                    if(throwable1 == null) {
                        this.downstream.onComplete();
                    }
                    else {
                        this.downstream.onError(throwable1);
                    }
                    this.worker.dispose();
                    return;
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }

        void drainNormal() {
            Object object0;
            SimpleQueue simpleQueue0 = this.queue;
            Observer observer0 = this.downstream;
            int v = 1;
            do {
                if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.done, simpleQueue0.isEmpty(), observer0)) {
                    return;
                }
                while(true) {
                label_5:
                    boolean z = this.done;
                    try {
                        object0 = simpleQueue0.poll();
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwIfFatal(throwable0);
                        this.disposed = true;
                        this.upstream.dispose();
                        simpleQueue0.clear();
                        observer0.onError(throwable0);
                        this.worker.dispose();
                        return;
                    }
                    boolean z1 = object0 == null;
                    if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, z1, observer0)) {
                        return;
                    }
                    if(!z1) {
                        observer0.onNext(object0);
                        goto label_5;
                    }
                    v = this.addAndGet(-v);
                    if(v != 0) {
                        break;
                    }
                    return;
                }
            }
            while(true);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override
        public void run() {
        }

        void schedule() {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Scheduler scheduler;

    public ObservableObserveOn(ObservableSource observableSource0, Scheduler scheduler0, boolean z, int v) {
        super(observableSource0);
        this.scheduler = scheduler0;
        this.delayError = z;
        this.bufferSize = v;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

