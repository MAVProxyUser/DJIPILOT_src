package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.observers.DisposableObserver;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class ObservableBufferExactBoundary extends AbstractObservableWithUpstream {
    static final class BufferBoundaryObserver extends DisposableObserver {
        final BufferExactBoundaryObserver nlC;

        BufferBoundaryObserver(BufferExactBoundaryObserver observableBufferExactBoundary$BufferExactBoundaryObserver0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.nlC.onComplete();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.nlC.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            this.nlC.next();
        }
    }

    static final class BufferExactBoundaryObserver extends QueueDrainObserver implements Observer, Disposable {
        Collection buffer;
        final Callable bufferSupplier;
        Disposable njl;
        final ObservableSource nlB;
        Disposable upstream;

        BufferExactBoundaryObserver(Observer observer0, Callable callable0, ObservableSource observableSource0) {
        }

        @Override  // io.reactivex.internal.observers.QueueDrainObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Collection collection0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void next() {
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

    final Callable bufferSupplier;
    final ObservableSource nlB;

    public ObservableBufferExactBoundary(ObservableSource observableSource0, ObservableSource observableSource1, Callable callable0) {
        super(observableSource0);
        this.nlB = observableSource1;
        this.bufferSupplier = callable0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

