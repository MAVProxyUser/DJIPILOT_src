package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import dji.thirdparty.io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundary extends AbstractObservableWithUpstream {
    static final class WindowBoundaryInnerObserver extends DisposableObserver {
        boolean done;
        final WindowBoundaryMainObserver parent;

        WindowBoundaryInnerObserver(WindowBoundaryMainObserver observableWindowBoundary$WindowBoundaryMainObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.parent.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }
    }

    static final class WindowBoundaryMainObserver extends QueueDrainObserver implements Disposable {
        static final Object NEXT;
        final AtomicReference boundary;
        final int bufferSize;
        final ObservableSource other;
        Disposable s;
        UnicastSubject window;
        final AtomicLong windows;

        static {
        }

        WindowBoundaryMainObserver(Observer observer0, ObservableSource observableSource0, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drainLoop() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void next() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            if(this.enter()) {
                this.drainLoop();
            }
            if(this.windows.decrementAndGet() == 0L) {
                DisposableHelper.dispose(this.boundary);
            }
            this.actual.onComplete();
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

    final int bufferSize;
    final ObservableSource other;

    public ObservableWindowBoundary(ObservableSource observableSource0, ObservableSource observableSource1, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

