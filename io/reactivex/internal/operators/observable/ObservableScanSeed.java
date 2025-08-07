package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;

public final class ObservableScanSeed extends AbstractObservableWithUpstream {
    static final class ScanSeedObserver implements Observer, Disposable {
        final BiFunction accumulator;
        boolean done;
        final Observer downstream;
        Disposable upstream;
        Object value;

        ScanSeedObserver(Observer observer0, BiFunction biFunction0, Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
                this.downstream.onNext(this.value);
            }
        }
    }

    final BiFunction accumulator;
    final Callable seedSupplier;

    public ObservableScanSeed(ObservableSource observableSource0, Callable callable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

