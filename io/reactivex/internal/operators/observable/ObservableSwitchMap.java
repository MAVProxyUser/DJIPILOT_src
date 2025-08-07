package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSwitchMap extends AbstractObservableWithUpstream {
    static final class SwitchMapInnerObserver extends AtomicReference implements Observer {
        final int bufferSize;
        volatile boolean done;
        final long index;
        final SwitchMapObserver parent;
        volatile SimpleQueue queue;
        private static final long serialVersionUID;

        SwitchMapInnerObserver(SwitchMapObserver observableSwitchMap$SwitchMapObserver0, long v, int v1) {
        }

        public void cancel() {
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
            if(DisposableHelper.setOnce(this, disposable0)) {
                if((disposable0 instanceof QueueDisposable)) {
                    int v = ((QueueDisposable)disposable0).requestFusion(7);
                    if(v == 1) {
                        this.queue = (QueueDisposable)disposable0;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if(v == 2) {
                        this.queue = (QueueDisposable)disposable0;
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue(this.bufferSize);
            }
        }
    }

    static final class SwitchMapObserver extends AtomicInteger implements Observer, Disposable {
        final AtomicReference active;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable errors;
        final Function mapper;
        static final SwitchMapInnerObserver nmv;
        private static final long serialVersionUID;
        volatile long unique;
        Disposable upstream;

        static {
            SwitchMapObserver.nmv = new SwitchMapInnerObserver(null, -1L, 1);
            SwitchMapObserver.nmv.cancel();
        }

        SwitchMapObserver(Observer observer0, Function function0, int v, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeInner() {
            SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0 = (SwitchMapInnerObserver)this.active.get();
            SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver1 = SwitchMapObserver.nmv;
            if(observableSwitchMap$SwitchMapInnerObserver0 != observableSwitchMap$SwitchMapInnerObserver1) {
                SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver2 = (SwitchMapInnerObserver)this.active.getAndSet(observableSwitchMap$SwitchMapInnerObserver1);
                if(observableSwitchMap$SwitchMapInnerObserver2 != SwitchMapObserver.nmv && observableSwitchMap$SwitchMapInnerObserver2 != null) {
                    observableSwitchMap$SwitchMapInnerObserver2.cancel();
                }
            }
        }

        void drain() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                this.drain();
            }
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(!this.done && (this.errors.addThrowable(throwable0))) {
                if(!this.delayErrors) {
                    this.disposeInner();
                }
                this.done = true;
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
    }

    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;

    public ObservableSwitchMap(ObservableSource observableSource0, Function function0, int v, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

