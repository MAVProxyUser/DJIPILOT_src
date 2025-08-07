package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableBufferBoundary extends AbstractObservableWithUpstream {
    static final class BufferBoundaryObserver extends AtomicInteger implements Observer, Disposable {
        static final class BufferOpenObserver extends AtomicReference implements Observer, Disposable {
            final BufferBoundaryObserver parent;
            private static final long serialVersionUID;

            BufferOpenObserver(BufferBoundaryObserver observableBufferBoundary$BufferBoundaryObserver0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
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
        }

        final Function bufferClose;
        final ObservableSource bufferOpen;
        final Callable bufferSupplier;
        Map buffers;
        volatile boolean cancelled;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable errors;
        long index;
        final CompositeDisposable observers;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        BufferBoundaryObserver(Observer observer0, ObservableSource observableSource0, Function function0, Callable callable0) {
            this.downstream = observer0;
            this.bufferSupplier = callable0;
            this.bufferOpen = observableSource0;
            this.bufferClose = function0;
            this.queue = new SpscLinkedArrayQueue(Observable.bufferSize());
            this.observers = new CompositeDisposable();
            this.upstream = new AtomicReference();
            this.buffers = new LinkedHashMap();
            this.errors = new AtomicThrowable();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0, Throwable throwable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferOpenObserver observableBufferBoundary$BufferBoundaryObserver$BufferOpenObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferCloseObserver observableBufferBoundary$BufferCloseObserver0, long v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if(DisposableHelper.dispose(this.upstream)) {
                this.cancelled = true;
                this.observers.dispose();
                synchronized(this) {
                    this.buffers = null;
                }
                if(this.getAndIncrement() != 0) {
                    this.queue.clear();
                    return;
                }
            }
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            Observer observer0 = this.downstream;
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
            int v = 1;
            while(true) {
            label_5:
                if(this.cancelled) {
                    spscLinkedArrayQueue0.clear();
                    return;
                }
                boolean z = this.done;
                if((z) && this.errors.get() != null) {
                    spscLinkedArrayQueue0.clear();
                    observer0.onError(this.errors.terminate());
                    return;
                }
                Collection collection0 = (Collection)spscLinkedArrayQueue0.poll();
                int v1 = collection0 == null ? 1 : 0;
                if((z) && v1 != 0) {
                    observer0.onComplete();
                    return;
                }
                if(v1 != 0) {
                    v = this.addAndGet(-v);
                    if(v != 0) {
                        goto label_5;
                    }
                    return;
                }
                observer0.onNext(collection0);
            }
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

        void open(Object object0) {
        }
    }

    static final class BufferCloseObserver extends AtomicReference implements Observer, Disposable {
        final long index;
        final BufferBoundaryObserver parent;
        private static final long serialVersionUID;

        BufferCloseObserver(BufferBoundaryObserver observableBufferBoundary$BufferBoundaryObserver0, long v) {
            this.parent = observableBufferBoundary$BufferBoundaryObserver0;
            this.index = v;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == DisposableHelper.DISPOSED;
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

    final Function bufferClose;
    final ObservableSource bufferOpen;
    final Callable bufferSupplier;

    public ObservableBufferBoundary(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, Callable callable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

