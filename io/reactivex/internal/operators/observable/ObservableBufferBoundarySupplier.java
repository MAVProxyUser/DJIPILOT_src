package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.DisposableObserver;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableBufferBoundarySupplier extends AbstractObservableWithUpstream {
    static final class BufferBoundaryObserver extends DisposableObserver {
        final BufferBoundarySupplierObserver nlA;
        boolean once;

        BufferBoundaryObserver(BufferBoundarySupplierObserver observableBufferBoundarySupplier$BufferBoundarySupplierObserver0) {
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
    }

    static final class BufferBoundarySupplierObserver extends QueueDrainObserver implements Observer, Disposable {
        final Callable boundarySupplier;
        Collection buffer;
        final Callable bufferSupplier;
        final AtomicReference other;
        Disposable upstream;

        BufferBoundarySupplierObserver(Observer observer0, Callable callable0, Callable callable1) {
        }

        @Override  // io.reactivex.internal.observers.QueueDrainObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Collection collection0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeOther() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void next() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            Collection collection0;
            synchronized(this) {
                collection0 = this.buffer;
                if(collection0 == null) {
                    return;
                }
                this.buffer = null;
            }
            this.queue.offer(collection0);
            this.done = true;
            if(this.enter()) {
                QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.queue, this.downstream, false, this, this);
            }
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            synchronized(this) {
                Collection collection0 = this.buffer;
                if(collection0 == null) {
                    return;
                }
                collection0.add(object0);
                return;
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Callable boundarySupplier;
    final Callable bufferSupplier;

    public ObservableBufferBoundarySupplier(ObservableSource observableSource0, Callable callable0, Callable callable1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

