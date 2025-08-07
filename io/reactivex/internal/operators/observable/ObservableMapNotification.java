package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

public final class ObservableMapNotification extends AbstractObservableWithUpstream {
    static final class MapNotificationObserver implements Observer, Disposable {
        final Observer downstream;
        final Callable onCompleteSupplier;
        final Function onErrorMapper;
        final Function onNextMapper;
        Disposable upstream;

        MapNotificationObserver(Observer observer0, Function function0, Function function1, Callable callable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            ObservableSource observableSource0;
            try {
                observableSource0 = (ObservableSource)ObjectHelper.requireNonNull(this.onCompleteSupplier.call(), "The onComplete ObservableSource returned is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onNext(observableSource0);
            this.downstream.onComplete();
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
            }
        }
    }

    final Callable onCompleteSupplier;
    final Function onErrorMapper;
    final Function onNextMapper;

    public ObservableMapNotification(ObservableSource observableSource0, Function function0, Function function1, Callable callable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

