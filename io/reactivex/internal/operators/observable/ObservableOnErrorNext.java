package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;

public final class ObservableOnErrorNext extends AbstractObservableWithUpstream {
    static final class OnErrorNextObserver implements Observer {
        final boolean allowFatal;
        boolean done;
        final Observer downstream;
        final Function nextSupplier;
        final SequentialDisposable nma;
        boolean once;

        OnErrorNextObserver(Observer observer0, Function function0, boolean z) {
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

    final boolean allowFatal;
    final Function nextSupplier;

    public ObservableOnErrorNext(ObservableSource observableSource0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

