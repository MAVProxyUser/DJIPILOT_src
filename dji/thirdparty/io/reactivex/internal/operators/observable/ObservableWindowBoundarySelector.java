package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import dji.thirdparty.io.reactivex.subjects.UnicastSubject;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundarySelector extends AbstractObservableWithUpstream {
    static final class OperatorWindowBoundaryCloseObserver extends DisposableObserver {
        boolean done;
        final WindowBoundaryMainObserver parent;
        final UnicastSubject w;

        OperatorWindowBoundaryCloseObserver(WindowBoundaryMainObserver observableWindowBoundarySelector$WindowBoundaryMainObserver0, UnicastSubject unicastSubject0) {
            this.parent = observableWindowBoundarySelector$WindowBoundaryMainObserver0;
            this.w = unicastSubject0;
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

    static final class OperatorWindowBoundaryOpenObserver extends DisposableObserver {
        final WindowBoundaryMainObserver parent;

        OperatorWindowBoundaryOpenObserver(WindowBoundaryMainObserver observableWindowBoundarySelector$WindowBoundaryMainObserver0) {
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

    static final class WindowBoundaryMainObserver extends QueueDrainObserver implements Disposable {
        final AtomicReference boundary;
        final int bufferSize;
        final Function close;
        final ObservableSource open;
        final CompositeDisposable resources;
        Disposable s;
        final AtomicLong windows;
        final List ws;

        WindowBoundaryMainObserver(Observer observer0, ObservableSource observableSource0, Function function0, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver
        public void accept(Observer observer0, Object object0) {
        }

        void close(OperatorWindowBoundaryCloseObserver observableWindowBoundarySelector$OperatorWindowBoundaryCloseObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeBoundary() {
        }

        void drainLoop() {
        }

        void error(Throwable throwable0) {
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
            if(this.enter()) {
                this.drainLoop();
            }
            if(this.windows.decrementAndGet() == 0L) {
                this.resources.dispose();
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
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                this.actual.onSubscribe(this);
                if(this.cancelled) {
                    return;
                }
                OperatorWindowBoundaryOpenObserver observableWindowBoundarySelector$OperatorWindowBoundaryOpenObserver0 = new OperatorWindowBoundaryOpenObserver(this);
                if(this.boundary.compareAndSet(null, observableWindowBoundarySelector$OperatorWindowBoundaryOpenObserver0)) {
                    this.windows.getAndIncrement();
                    this.open.subscribe(observableWindowBoundarySelector$OperatorWindowBoundaryOpenObserver0);
                }
            }
        }

        void open(Object object0) {
            this.queue.offer(new WindowOperation(null, object0));
            if(this.enter()) {
                this.drainLoop();
            }
        }
    }

    static final class WindowOperation {
        final Object open;
        final UnicastSubject w;

        WindowOperation(UnicastSubject unicastSubject0, Object object0) {
        }
    }

    final int bufferSize;
    final Function close;
    final ObservableSource open;

    public ObservableWindowBoundarySelector(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, int v) {
        super(observableSource0);
        this.open = observableSource1;
        this.close = function0;
        this.bufferSize = v;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

