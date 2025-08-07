package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableAmb extends Observable {
    static final class AmbCoordinator implements Disposable {
        final Observer actual;
        final AmbInnerObserver[] observers;
        final AtomicInteger winner;

        AmbCoordinator(Observer observer0, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(this.winner.get() != -1) {
                this.winner.lazySet(-1);
                AmbInnerObserver[] arr_observableAmb$AmbInnerObserver = this.observers;
                for(int v = 0; v < arr_observableAmb$AmbInnerObserver.length; ++v) {
                    arr_observableAmb$AmbInnerObserver[v].dispose();
                }
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.winner.get() == -1;
        }

        public void subscribe(ObservableSource[] arr_observableSource) {
        }

        public boolean win(int v) {
        }
    }

    static final class AmbInnerObserver extends AtomicReference implements Observer {
        final Observer actual;
        final int index;
        final AmbCoordinator parent;
        private static final long serialVersionUID;
        boolean won;

        AmbInnerObserver(AmbCoordinator observableAmb$AmbCoordinator0, int v, Observer observer0) {
        }

        public void dispose() {
            DisposableHelper.dispose(this);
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

    final ObservableSource[] sources;
    final Iterable sourcesIterable;

    public ObservableAmb(ObservableSource[] arr_observableSource, Iterable iterable0) {
        this.sources = arr_observableSource;
        this.sourcesIterable = iterable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

