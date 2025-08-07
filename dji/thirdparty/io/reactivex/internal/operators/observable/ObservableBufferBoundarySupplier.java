package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableBufferBoundarySupplier extends AbstractObservableWithUpstream {
    static final class BufferBoundaryObserver extends DisposableObserver {
        boolean once;
        final BufferBoundarySupplierObserver parent;

        BufferBoundaryObserver(BufferBoundarySupplierObserver observableBufferBoundarySupplier$BufferBoundarySupplierObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.once) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.once = true;
            this.parent.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }
    }

    static final class BufferBoundarySupplierObserver extends QueueDrainObserver implements Observer, Disposable {
        final Callable boundarySupplier;
        Collection buffer;
        final Callable bufferSupplier;
        final AtomicReference other;
        Disposable s;

        BufferBoundarySupplierObserver(Observer observer0, Callable callable0, Callable callable1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver
        public void accept(Observer observer0, Object object0) {
        }

        public void accept(Observer observer0, Collection collection0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeOther() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void next() {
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

    final Callable boundarySupplier;
    final Callable bufferSupplier;

    public ObservableBufferBoundarySupplier(ObservableSource observableSource0, Callable callable0, Callable callable1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

