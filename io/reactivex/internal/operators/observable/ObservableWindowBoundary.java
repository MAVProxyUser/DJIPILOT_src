package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundary extends AbstractObservableWithUpstream {
    static final class WindowBoundaryInnerObserver extends DisposableObserver {
        boolean done;
        final WindowBoundaryMainObserver nmA;

        WindowBoundaryInnerObserver(WindowBoundaryMainObserver observableWindowBoundary$WindowBoundaryMainObserver0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.nmA.innerComplete();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }
    }

    static final class WindowBoundaryMainObserver extends AtomicInteger implements Observer, Disposable, Runnable {
        final WindowBoundaryInnerObserver boundaryObserver;
        final int capacityHint;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable errors;
        static final Object nku;
        final MpscLinkedQueue queue;
        private static final long serialVersionUID;
        final AtomicBoolean stopWindows;
        final AtomicReference upstream;
        UnicastSubject window;
        final AtomicInteger windows;

        static {
        }

        WindowBoundaryMainObserver(Observer observer0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            Observer observer0 = this.downstream;
            MpscLinkedQueue mpscLinkedQueue0 = this.queue;
            AtomicThrowable atomicThrowable0 = this.errors;
            int v = 1;
            while(true) {
            label_6:
                if(this.windows.get() == 0) {
                    mpscLinkedQueue0.clear();
                    this.window = null;
                    return;
                }
                UnicastSubject unicastSubject0 = this.window;
                boolean z = this.done;
                if((z) && atomicThrowable0.get() != null) {
                    mpscLinkedQueue0.clear();
                    Throwable throwable0 = atomicThrowable0.terminate();
                    if(unicastSubject0 != null) {
                        this.window = null;
                        unicastSubject0.onError(throwable0);
                    }
                    observer0.onError(throwable0);
                    return;
                }
                Object object0 = mpscLinkedQueue0.poll();
                int v1 = object0 == null ? 1 : 0;
                if((z) && v1 != 0) {
                    Throwable throwable1 = atomicThrowable0.terminate();
                    if(throwable1 == null) {
                        if(unicastSubject0 != null) {
                            this.window = null;
                            unicastSubject0.onComplete();
                        }
                        observer0.onComplete();
                        return;
                    }
                    if(unicastSubject0 != null) {
                        this.window = null;
                        unicastSubject0.onError(throwable1);
                    }
                    observer0.onError(throwable1);
                    return;
                }
                if(v1 != 0) {
                    v = this.addAndGet(-v);
                    if(v != 0) {
                        goto label_6;
                    }
                    return;
                }
                if(object0 != WindowBoundaryMainObserver.nku) {
                    unicastSubject0.onNext(object0);
                    goto label_6;
                }
                if(unicastSubject0 != null) {
                    this.window = null;
                    unicastSubject0.onComplete();
                }
                if(this.stopWindows.get()) {
                    goto label_6;
                }
                UnicastSubject unicastSubject1 = UnicastSubject.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.capacityHint, this);
                this.window = unicastSubject1;
                this.windows.getAndIncrement();
                observer0.onNext(unicastSubject1);
            }
        }

        void ejf() {
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
            DisposableHelper.dispose(this.upstream);
            if(this.errors.addThrowable(throwable0)) {
                this.done = true;
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

        @Override
        public void run() {
        }
    }

    final int capacityHint;
    final ObservableSource other;

    public ObservableWindowBoundary(ObservableSource observableSource0, ObservableSource observableSource1, int v) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

