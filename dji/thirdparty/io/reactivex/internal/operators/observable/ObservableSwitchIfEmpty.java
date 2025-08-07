package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;

public final class ObservableSwitchIfEmpty extends AbstractObservableWithUpstream {
    static final class SwitchIfEmptyObserver implements Observer {
        final Observer actual;
        final SequentialDisposable arbiter;
        boolean empty;
        final ObservableSource other;

        SwitchIfEmptyObserver(Observer observer0, ObservableSource observableSource0) {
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

    final ObservableSource other;

    public ObservableSwitchIfEmpty(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

