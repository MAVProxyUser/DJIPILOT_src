package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.ArrayCompositeDisposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.observers.SerializedObserver;

public final class ObservableSkipUntil extends AbstractObservableWithUpstream {
    static final class SkipUntilObserver implements Observer {
        final Observer actual;
        final ArrayCompositeDisposable frc;
        volatile boolean notSkipping;
        boolean notSkippingLocal;
        Disposable s;

        SkipUntilObserver(Observer observer0, ArrayCompositeDisposable arrayCompositeDisposable0) {
            this.actual = observer0;
            this.frc = arrayCompositeDisposable0;
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.notSkippingLocal) {
                this.actual.onNext(object0);
                return;
            }
            if(this.notSkipping) {
                this.notSkippingLocal = true;
                this.actual.onNext(object0);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ObservableSource other;

    public ObservableSkipUntil(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSkipUntil.1 implements Observer {
            Disposable s;
            final ArrayCompositeDisposable val$frc;
            final SerializedObserver val$serial;
            final SkipUntilObserver val$sus;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSkipUntil.1(ObservableSkipUntil observableSkipUntil0, ArrayCompositeDisposable arrayCompositeDisposable0, SkipUntilObserver observableSkipUntil$SkipUntilObserver0, SerializedObserver serializedObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onError(Throwable throwable0) {
                this.val$frc.dispose();
                this.val$serial.onError(throwable0);
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
                if(DisposableHelper.validate(this.s, disposable0)) {
                    this.s = disposable0;
                    this.val$frc.setResource(1, disposable0);
                }
            }
        }

    }
}

