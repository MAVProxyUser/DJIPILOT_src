package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.ErrorMode;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableConcatMap extends AbstractObservableWithUpstream {
    static final class ConcatMapDelayErrorObserver extends AtomicInteger implements Observer, Disposable {
        static final class DelayErrorInnerObserver implements Observer {
            final Observer actual;
            final ConcatMapDelayErrorObserver parent;

            DelayErrorInnerObserver(Observer observer0, ConcatMapDelayErrorObserver observableConcatMap$ConcatMapDelayErrorObserver0) {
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

        volatile boolean active;
        final Observer actual;
        final SequentialDisposable arbiter;
        final int bufferSize;
        volatile boolean cancelled;
        Disposable d;
        volatile boolean done;
        final AtomicThrowable error;
        final Function mapper;
        final DelayErrorInnerObserver observer;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;
        final boolean tillTheEnd;

        ConcatMapDelayErrorObserver(Observer observer0, Function function0, int v, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.d.isDisposed();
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

    static final class SourceObserver extends AtomicInteger implements Observer, Disposable {
        static final class InnerObserver implements Observer {
            final Observer actual;
            final SourceObserver parent;

            InnerObserver(Observer observer0, SourceObserver observableConcatMap$SourceObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onError(Throwable throwable0) {
                this.parent.dispose();
                this.actual.onError(throwable0);
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

        volatile boolean active;
        final Observer actual;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        int fusionMode;
        final Observer inner;
        final Function mapper;
        SimpleQueue queue;
        Disposable s;
        final SequentialDisposable sa;
        private static final long serialVersionUID;

        SourceObserver(Observer observer0, Function function0, int v) {
            this.actual = observer0;
            this.mapper = function0;
            this.bufferSize = v;
            this.inner = new InnerObserver(observer0, this);
            this.sa = new SequentialDisposable();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        void innerComplete() {
        }

        void innerSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.dispose();
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            if(this.fusionMode == 0) {
                this.queue.offer(object0);
            }
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final ErrorMode delayErrors;
    final Function mapper;

    public ObservableConcatMap(ObservableSource observableSource0, Function function0, int v, ErrorMode errorMode0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

