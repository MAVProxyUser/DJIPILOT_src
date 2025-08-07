package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.InnerQueuedObserverSupport;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableConcatMapEager extends AbstractObservableWithUpstream {
    static final class ConcatMapEagerMainObserver extends AtomicInteger implements Observer, Disposable, InnerQueuedObserverSupport {
        int activeCount;
        volatile boolean cancelled;
        InnerQueuedObserver current;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable error;
        final ErrorMode errorMode;
        final Function mapper;
        final int maxConcurrency;
        final ArrayDeque observers;
        final int prefetch;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;
        Disposable upstream;

        ConcatMapEagerMainObserver(Observer observer0, Function function0, int v, int v1, ErrorMode errorMode0) {
        }

        @Override  // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerQueuedObserver innerQueuedObserver0) {
        }

        @Override  // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerQueuedObserver innerQueuedObserver0, Object object0) {
        }

        @Override  // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerQueuedObserver innerQueuedObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
                this.disposeAll();
            }
        }

        void disposeAll() {
        }

        @Override  // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public void drain() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.done = true;
            this.drain();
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
    }

    final ErrorMode errorMode;
    final Function mapper;
    final int maxConcurrency;
    final int prefetch;

    public ObservableConcatMapEager(ObservableSource observableSource0, Function function0, ErrorMode errorMode0, int v, int v1) {
        super(observableSource0);
        this.mapper = function0;
        this.errorMode = errorMode0;
        this.maxConcurrency = v;
        this.prefetch = v1;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

