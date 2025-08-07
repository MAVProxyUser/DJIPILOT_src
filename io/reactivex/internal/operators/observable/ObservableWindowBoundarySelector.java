package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundarySelector extends AbstractObservableWithUpstream {
    static final class OperatorWindowBoundaryCloseObserver extends DisposableObserver {
        boolean done;
        final WindowBoundaryMainObserver nmC;
        final UnicastSubject nmD;

        OperatorWindowBoundaryCloseObserver(WindowBoundaryMainObserver observableWindowBoundarySelector$WindowBoundaryMainObserver0, UnicastSubject unicastSubject0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.nmC.error(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            this.dispose();
            this.onComplete();
        }
    }

    static final class OperatorWindowBoundaryOpenObserver extends DisposableObserver {
        final WindowBoundaryMainObserver nmC;

        OperatorWindowBoundaryOpenObserver(WindowBoundaryMainObserver observableWindowBoundarySelector$WindowBoundaryMainObserver0) {
            this.nmC = observableWindowBoundarySelector$WindowBoundaryMainObserver0;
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

    static final class WindowBoundaryMainObserver extends QueueDrainObserver implements Disposable {
        final AtomicReference boundary;
        final int bufferSize;
        final Function nkw;
        final CompositeDisposable nkz;
        final ObservableSource nmB;
        Disposable upstream;
        final AtomicLong windows;
        final List ws;

        WindowBoundaryMainObserver(Observer observer0, ObservableSource observableSource0, Function function0, int v) {
        }

        @Override  // io.reactivex.internal.observers.QueueDrainObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OperatorWindowBoundaryCloseObserver observableWindowBoundarySelector$OperatorWindowBoundaryCloseObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeBoundary() {
        }

        void drainLoop() {
        }

        void error(Throwable throwable0) {
            this.upstream.dispose();
            this.nkz.dispose();
            this.onError(throwable0);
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

    static final class WindowOperation {
        final UnicastSubject nmD;
        final Object open;

        WindowOperation(UnicastSubject unicastSubject0, Object object0) {
        }
    }

    final int bufferSize;
    final Function nkw;
    final ObservableSource nmB;

    public ObservableWindowBoundarySelector(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, int v) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

