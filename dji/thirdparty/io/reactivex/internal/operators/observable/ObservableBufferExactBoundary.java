package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver;
import dji.thirdparty.io.reactivex.internal.queue.MpscLinkedQueue;
import dji.thirdparty.io.reactivex.internal.util.QueueDrainHelper;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class ObservableBufferExactBoundary extends AbstractObservableWithUpstream {
    static final class BufferBoundaryObserver extends DisposableObserver {
        final BufferExactBoundaryObserver parent;

        BufferBoundaryObserver(BufferExactBoundaryObserver observableBufferExactBoundary$BufferExactBoundaryObserver0) {
            this.parent = observableBufferExactBoundary$BufferExactBoundaryObserver0;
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
    }

    static final class BufferExactBoundaryObserver extends QueueDrainObserver implements Observer, Disposable {
        final ObservableSource boundary;
        Collection buffer;
        final Callable bufferSupplier;
        Disposable other;
        Disposable s;

        BufferExactBoundaryObserver(Observer observer0, Callable callable0, ObservableSource observableSource0) {
            super(observer0, new MpscLinkedQueue());
            this.bufferSupplier = callable0;
            this.boundary = observableSource0;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver
        public void accept(Observer observer0, Object object0) {
        }

        public void accept(Observer observer0, Collection collection0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void next() {
            Collection collection1;
            Collection collection0;
            try {
                collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.dispose();
                this.actual.onError(throwable0);
                return;
            }
            synchronized(this) {
                collection1 = this.buffer;
                if(collection1 == null) {
                    return;
                }
                this.buffer = collection0;
            }
            this.fastPathEmit(collection1, false, this);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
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
                QueueDrainHelper.drainLoop(this.queue, this.actual, false, this, this);
            }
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

    final ObservableSource boundary;
    final Callable bufferSupplier;

    public ObservableBufferExactBoundary(ObservableSource observableSource0, ObservableSource observableSource1, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

