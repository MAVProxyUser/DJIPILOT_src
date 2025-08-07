package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

public final class ObservableMapNotification extends AbstractObservableWithUpstream {
    static final class MapNotificationObserver implements Observer, Disposable {
        final Observer actual;
        final Callable onCompleteSupplier;
        final Function onErrorMapper;
        final Function onNextMapper;
        Disposable s;

        MapNotificationObserver(Observer observer0, Function function0, Function function1, Callable callable0) {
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
            ObservableSource observableSource0;
            try {
                observableSource0 = (ObservableSource)ObjectHelper.requireNonNull(this.onErrorMapper.apply(throwable0), "The onError publisher returned is null");
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                this.actual.onError(throwable1);
                return;
            }
            this.actual.onNext(observableSource0);
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                this.actual.onSubscribe(this);
            }
        }
    }

    final Callable onCompleteSupplier;
    final Function onErrorMapper;
    final Function onNextMapper;

    public ObservableMapNotification(ObservableSource observableSource0, Function function0, Function function1, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

