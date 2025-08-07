package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;

public final class ObservableOnErrorNext extends AbstractObservableWithUpstream {
    static final class OnErrorNextObserver implements Observer {
        final Observer actual;
        final boolean allowFatal;
        final SequentialDisposable arbiter;
        boolean done;
        final Function nextSupplier;
        boolean once;

        OnErrorNextObserver(Observer observer0, Function function0, boolean z) {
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

    final boolean allowFatal;
    final Function nextSupplier;

    public ObservableOnErrorNext(ObservableSource observableSource0, Function function0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

