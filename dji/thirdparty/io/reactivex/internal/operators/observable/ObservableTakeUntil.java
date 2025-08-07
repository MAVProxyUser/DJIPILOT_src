package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.ArrayCompositeDisposable;
import dji.thirdparty.io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableTakeUntil extends AbstractObservableWithUpstream {
    static final class TakeUntilObserver extends AtomicBoolean implements Observer {
        final Observer actual;
        final ArrayCompositeDisposable frc;
        Disposable s;
        private static final long serialVersionUID;

        TakeUntilObserver(Observer observer0, ArrayCompositeDisposable arrayCompositeDisposable0) {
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

    public ObservableTakeUntil(ObservableSource observableSource0, ObservableSource observableSource1) {
        super(observableSource0);
        this.other = observableSource1;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTakeUntil.1 implements Observer {
            final ArrayCompositeDisposable val$frc;
            final SerializedObserver val$serial;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTakeUntil.1(ObservableTakeUntil observableTakeUntil0, ArrayCompositeDisposable arrayCompositeDisposable0, SerializedObserver serializedObserver0) {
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

