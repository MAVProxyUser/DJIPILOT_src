package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueDisposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.observers.BasicIntQueueDisposable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;

public final class ObservableObserveOn extends AbstractObservableWithUpstream {
    static final class ObserveOnObserver extends BasicIntQueueDisposable implements Observer, Runnable {
        final Observer actual;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        boolean outputFused;
        SimpleQueue queue;
        Disposable s;
        private static final long serialVersionUID;
        int sourceMode;
        final Worker worker;

        ObserveOnObserver(Observer observer0, Worker scheduler$Worker0, boolean z, int v) {
        }

        boolean checkTerminated(boolean z, boolean z1, Observer observer0) {
            if(this.cancelled) {
                this.queue.clear();
                return true;
            }
            if(z) {
                Throwable throwable0 = this.error;
                if(!this.delayError) {
                    if(throwable0 != null) {
                        this.queue.clear();
                        observer0.onError(throwable0);
                        this.worker.dispose();
                        return true;
                    }
                    if(z1) {
                        observer0.onComplete();
                        this.worker.dispose();
                        return true;
                    }
                }
                else if(z1) {
                    if(throwable0 == null) {
                        observer0.onComplete();
                    }
                    else {
                        observer0.onError(throwable0);
                    }
                    this.worker.dispose();
                    return true;
                }
            }
            return false;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drainFused() {
        }

        void drainNormal() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                if((disposable0 instanceof QueueDisposable)) {
                    int v = ((QueueDisposable)disposable0).requestFusion(7);
                    if(v == 1) {
                        this.sourceMode = 1;
                        this.queue = (QueueDisposable)disposable0;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        this.schedule();
                        return;
                    }
                    if(v == 2) {
                        this.sourceMode = 2;
                        this.queue = (QueueDisposable)disposable0;
                        this.actual.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue(this.bufferSize);
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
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
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

