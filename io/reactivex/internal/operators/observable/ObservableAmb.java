package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableAmb extends Observable {
    static final class AmbCoordinator implements Disposable {
        final Observer downstream;
        final AmbInnerObserver[] nly;
        final AtomicInteger winner;

        AmbCoordinator(Observer observer0, int v) {
            this.winner = new AtomicInteger();
            this.downstream = observer0;
            this.nly = new AmbInnerObserver[v];
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource[] arr_observableSource) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if(this.winner.get() != -1) {
                this.winner.lazySet(-1);
                AmbInnerObserver[] arr_observableAmb$AmbInnerObserver = this.nly;
                for(int v = 0; v < arr_observableAmb$AmbInnerObserver.length; ++v) {
                    arr_observableAmb$AmbInnerObserver[v].dispose();
                }
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.winner.get() == -1;
        }

        public boolean win(int v) {
            int v1 = this.winner.get();
            if(v1 == 0) {
                if(this.winner.compareAndSet(0, v)) {
                    AmbInnerObserver[] arr_observableAmb$AmbInnerObserver = this.nly;
                    for(int v2 = 0; v2 < arr_observableAmb$AmbInnerObserver.length; ++v2) {
                        if(v2 + 1 != v) {
                            arr_observableAmb$AmbInnerObserver[v2].dispose();
                        }
                    }
                    return true;
                }
                return false;
            }
            return v1 == v;
        }
    }

    static final class AmbInnerObserver extends AtomicReference implements Observer {
        final Observer downstream;
        final int index;
        final AmbCoordinator parent;
        private static final long serialVersionUID;
        boolean won;

        AmbInnerObserver(AmbCoordinator observableAmb$AmbCoordinator0, int v, Observer observer0) {
            this.parent = observableAmb$AmbCoordinator0;
            this.index = v;
            this.downstream = observer0;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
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

    final ObservableSource[] nlx;
    final Iterable sourcesIterable;

    public ObservableAmb(ObservableSource[] arr_observableSource, Iterable iterable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

