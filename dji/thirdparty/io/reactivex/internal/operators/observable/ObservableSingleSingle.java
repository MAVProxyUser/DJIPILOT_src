package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.NoSuchElementException;

public final class ObservableSingleSingle extends Single {
    static final class SingleElementObserver implements Observer, Disposable {
        final SingleObserver actual;
        final Object defaultValue;
        boolean done;
        Disposable s;
        Object value;

        SingleElementObserver(SingleObserver singleObserver0, Object object0) {
            this.actual = singleObserver0;
            this.defaultValue = object0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.s.isDisposed();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            Object object0 = this.value;
            this.value = null;
            if(object0 == null) {
                object0 = this.defaultValue;
            }
            if(object0 != null) {
                this.actual.onSuccess(object0);
                return;
            }
            NoSuchElementException noSuchElementException0 = new NoSuchElementException();
            this.actual.onError(noSuchElementException0);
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

    final Object defaultValue;
    final ObservableSource source;

    public ObservableSingleSingle(ObservableSource observableSource0, Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

