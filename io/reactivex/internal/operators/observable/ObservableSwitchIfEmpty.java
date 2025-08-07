package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;

public final class ObservableSwitchIfEmpty extends AbstractObservableWithUpstream {
    static final class SwitchIfEmptyObserver implements Observer {
        final Observer downstream;
        boolean empty;
        final SequentialDisposable nma;
        final ObservableSource other;

        SwitchIfEmptyObserver(Observer observer0, ObservableSource observableSource0) {
            this.downstream = observer0;
            this.other = observableSource0;
            this.empty = true;
            this.nma = new SequentialDisposable();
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

    final ObservableSource other;

    public ObservableSwitchIfEmpty(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

