package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWithLatestFrom extends AbstractObservableWithUpstream {
    static final class WithLatestFromObserver extends AtomicReference implements Observer, Disposable {
        final Observer actual;
        final BiFunction combiner;
        final AtomicReference other;
        final AtomicReference s;
        private static final long serialVersionUID;

        WithLatestFromObserver(Observer observer0, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

        public void otherError(Throwable throwable0) {
            DisposableHelper.dispose(this.s);
            this.actual.onError(throwable0);
        }

        public boolean setOther(Disposable disposable0) {
            return DisposableHelper.setOnce(this.other, disposable0);
        }
    }

    final BiFunction combiner;
    final ObservableSource other;

    public ObservableWithLatestFrom(ObservableSource observableSource0, BiFunction biFunction0, ObservableSource observableSource1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWithLatestFrom.1 implements Observer {
            final WithLatestFromObserver val$wlf;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWithLatestFrom.1(ObservableWithLatestFrom observableWithLatestFrom0, WithLatestFromObserver observableWithLatestFrom$WithLatestFromObserver0) {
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

    }
}

