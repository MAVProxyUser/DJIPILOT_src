package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatMap extends AbstractObservableWithUpstream {
    static final class ConcatMapDelayErrorObserver extends AtomicInteger implements Observer, Disposable {
        static final class DelayErrorInnerObserver extends AtomicReference implements Observer {
            final Observer downstream;
            final ConcatMapDelayErrorObserver parent;
            private static final long serialVersionUID;

            DelayErrorInnerObserver(Observer observer0, ConcatMapDelayErrorObserver observableConcatMap$ConcatMapDelayErrorObserver0) {
                this.downstream = observer0;
                this.parent = observableConcatMap$ConcatMapDelayErrorObserver0;
            }

            void dispose() {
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
        }

        volatile boolean active;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable error;
        final Function mapper;
        final DelayErrorInnerObserver observer;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;
        final boolean tillTheEnd;
        Disposable upstream;

        ConcatMapDelayErrorObserver(Observer observer0, Function function0, int v, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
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
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                if((disposable0 instanceof QueueDisposable)) {
                    int v = ((QueueDisposable)disposable0).requestFusion(3);
                    if(v == 1) {
                        this.sourceMode = 1;
                        this.queue = (QueueDisposable)disposable0;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if(v == 2) {
                        this.sourceMode = 2;
                        this.queue = (QueueDisposable)disposable0;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    static final class SourceObserver extends AtomicInteger implements Observer, Disposable {
        static final class InnerObserver extends AtomicReference implements Observer {
            final Observer downstream;
            final SourceObserver parent;
            private static final long serialVersionUID;

            InnerObserver(Observer observer0, SourceObserver observableConcatMap$SourceObserver0) {
            }

            void dispose() {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.replace(this, disposable0);
            }
        }

        volatile boolean active;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        final Observer downstream;
        int fusionMode;
        final InnerObserver inner;
        final Function mapper;
        SimpleQueue queue;
        private static final long serialVersionUID;
        Disposable upstream;

        SourceObserver(Observer observer0, Function function0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
            ObservableSource observableSource0;
            Object object0;
            if(this.getAndIncrement() != 0) {
                return;
            }
            do {
                if(this.disposed) {
                    this.queue.clear();
                    return;
                }
                if(!this.active) {
                    boolean z = this.done;
                    try {
                        object0 = this.queue.poll();
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwIfFatal(throwable0);
                        this.dispose();
                        this.queue.clear();
                        this.downstream.onError(throwable0);
                        return;
                    }
                    int v = object0 == null ? 1 : 0;
                    if((z) && v != 0) {
                        this.disposed = true;
                        this.downstream.onComplete();
                        return;
                    }
                    if(v == 0) {
                        try {
                            observableSource0 = (ObservableSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null ObservableSource");
                        }
                        catch(Throwable throwable1) {
                            Exceptions.throwIfFatal(throwable1);
                            this.dispose();
                            this.queue.clear();
                            this.downstream.onError(throwable1);
                            return;
                        }
                        this.active = true;
                        observableSource0.subscribe(this.inner);
                    }
                }
            }
            while(this.decrementAndGet() != 0);
        }

        void innerComplete() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.dispose();
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final Function mapper;
    final ErrorMode nlK;

    public ObservableConcatMap(ObservableSource observableSource0, Function function0, int v, ErrorMode errorMode0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

