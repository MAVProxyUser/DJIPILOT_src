package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableBufferBoundary extends AbstractObservableWithUpstream {
    static final class BufferBoundaryObserver extends QueueDrainObserver implements Disposable {
        final Function bufferClose;
        final ObservableSource bufferOpen;
        final Callable bufferSupplier;
        final List buffers;
        final CompositeDisposable resources;
        Disposable s;
        final AtomicInteger windows;

        BufferBoundaryObserver(Observer observer0, ObservableSource observableSource0, Function function0, Callable callable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver
        public void accept(Observer observer0, Object object0) {
        }

        public void accept(Observer observer0, Collection collection0) {
        }

        void close(Collection collection0, Disposable disposable0) {
            synchronized(this) {
                boolean z = this.buffers.remove(collection0);
            }
            if(z) {
                this.fastPathOrderedEmit(collection0, false, this);
            }
            if((this.resources.remove(disposable0)) && this.windows.decrementAndGet() == 0) {
                this.complete();
            }
        }

        void complete() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.resources.dispose();
            }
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
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                BufferOpenObserver observableBufferBoundary$BufferOpenObserver0 = new BufferOpenObserver(this);
                this.resources.add(observableBufferBoundary$BufferOpenObserver0);
                this.actual.onSubscribe(this);
                this.windows.lazySet(1);
                this.bufferOpen.subscribe(observableBufferBoundary$BufferOpenObserver0);
            }
        }

        void open(Object object0) {
        }

        void openFinished(Disposable disposable0) {
        }
    }

    static final class BufferCloseObserver extends DisposableObserver {
        boolean done;
        final BufferBoundaryObserver parent;
        final Collection value;

        BufferCloseObserver(Collection collection0, BufferBoundaryObserver observableBufferBoundary$BufferBoundaryObserver0) {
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

    static final class BufferOpenObserver extends DisposableObserver {
        boolean done;
        final BufferBoundaryObserver parent;

        BufferOpenObserver(BufferBoundaryObserver observableBufferBoundary$BufferBoundaryObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            this.parent.open(object0);
        }
    }

    final Function bufferClose;
    final ObservableSource bufferOpen;
    final Callable bufferSupplier;

    public ObservableBufferBoundary(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

