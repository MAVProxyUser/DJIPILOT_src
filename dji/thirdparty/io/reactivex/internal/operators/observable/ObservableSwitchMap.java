package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSwitchMap extends AbstractObservableWithUpstream {
    static final class SwitchMapInnerObserver extends AtomicReference implements Observer {
        volatile boolean done;
        final long index;
        final SwitchMapObserver parent;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;

        SwitchMapInnerObserver(SwitchMapObserver observableSwitchMap$SwitchMapObserver0, long v, int v1) {
        }

        public void cancel() {
            DisposableHelper.dispose(this);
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
            DisposableHelper.setOnce(this, disposable0);
        }
    }

    static final class SwitchMapObserver extends AtomicInteger implements Observer, Disposable {
        static final SwitchMapInnerObserver CANCELLED;
        final AtomicReference active;
        final Observer actual;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final AtomicThrowable errors;
        final Function mapper;
        Disposable s;
        private static final long serialVersionUID;
        volatile long unique;

        static {
            SwitchMapObserver.CANCELLED = new SwitchMapInnerObserver(null, -1L, 1);
            SwitchMapObserver.CANCELLED.cancel();
        }

        SwitchMapObserver(Observer observer0, Function function0, int v, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeInner() {
        }

        void drain() {
        }

        void innerError(SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                this.drain();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            ObservableSource observableSource0;
            long v = this.unique + 1L;
            this.unique = v;
            SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver0 = (SwitchMapInnerObserver)this.active.get();
            if(observableSwitchMap$SwitchMapInnerObserver0 != null) {
                observableSwitchMap$SwitchMapInnerObserver0.cancel();
            }
            try {
                observableSource0 = (ObservableSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The ObservableSource returned is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.s.dispose();
                this.onError(throwable0);
                return;
            }
            SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver1 = new SwitchMapInnerObserver(this, v, this.bufferSize);
            do {
                SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver2 = (SwitchMapInnerObserver)this.active.get();
                if(observableSwitchMap$SwitchMapInnerObserver2 == SwitchMapObserver.CANCELLED) {
                    return;
                }
            }
            while(!this.active.compareAndSet(observableSwitchMap$SwitchMapInnerObserver2, observableSwitchMap$SwitchMapInnerObserver1));
            observableSource0.subscribe(observableSwitchMap$SwitchMapInnerObserver1);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;

    public ObservableSwitchMap(ObservableSource observableSource0, Function function0, int v, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

