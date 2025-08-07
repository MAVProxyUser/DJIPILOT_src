package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.observers.InnerQueuedObserver;
import dji.thirdparty.io.reactivex.internal.observers.InnerQueuedObserverSupport;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableConcatMapEager extends AbstractObservableWithUpstream {
    static final class ConcatMapEagerMainObserver extends AtomicInteger implements Observer, Disposable, InnerQueuedObserverSupport {
        int activeCount;
        final Observer actual;
        volatile boolean cancelled;
        InnerQueuedObserver current;
        Disposable d;
        volatile boolean done;
        final AtomicThrowable error;
        final ErrorMode errorMode;
        final Function mapper;
        final int maxConcurrency;
        final ArrayDeque observers;
        final int prefetch;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;

        ConcatMapEagerMainObserver(Observer observer0, Function function0, int v, int v1, ErrorMode errorMode0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeAll() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void innerComplete(InnerQueuedObserver innerQueuedObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void innerError(InnerQueuedObserver innerQueuedObserver0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void innerNext(InnerQueuedObserver innerQueuedObserver0, Object object0) {
            innerQueuedObserver0.queue().offer(object0);
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final int maxConcurrency;
    final int prefetch;

    public ObservableConcatMapEager(ObservableSource observableSource0, Function function0, ErrorMode errorMode0, int v, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

