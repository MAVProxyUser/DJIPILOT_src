package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableBuffer extends AbstractObservableWithUpstream {
    static final class BufferExactObserver implements Observer, Disposable {
        final Observer actual;
        Collection buffer;
        final Callable bufferSupplier;
        final int count;
        Disposable s;
        int size;

        BufferExactObserver(Observer observer0, int v, Callable callable0) {
        }

        boolean createBuffer() {
            Collection collection0;
            try {
                collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "Empty buffer supplied");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.buffer = null;
                Disposable disposable0 = this.s;
                if(disposable0 == null) {
                    EmptyDisposable.error(throwable0, this.actual);
                    return false;
                }
                disposable0.dispose();
                this.actual.onError(throwable0);
                return false;
            }
            this.buffer = collection0;
            return true;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.s.dispose();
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

    static final class BufferSkipObserver extends AtomicBoolean implements Observer, Disposable {
        final Observer actual;
        final Callable bufferSupplier;
        final ArrayDeque buffers;
        final int count;
        long index;
        Disposable s;
        private static final long serialVersionUID;
        final int skip;

        BufferSkipObserver(Observer observer0, int v, int v1, Callable callable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.buffers.clear();
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Callable bufferSupplier;
    final int count;
    final int skip;

    public ObservableBuffer(ObservableSource observableSource0, int v, int v1, Callable callable0) {
        super(observableSource0);
        this.count = v;
        this.skip = v1;
        this.bufferSupplier = callable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

