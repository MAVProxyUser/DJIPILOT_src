package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public final class ObservableSingleMaybe extends Maybe {
    static final class SingleElementObserver implements Observer, Disposable {
        final MaybeObserver actual;
        boolean done;
        Disposable s;
        Object value;

        SingleElementObserver(MaybeObserver maybeObserver0) {
            this.actual = maybeObserver0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
                this.actual.onComplete();
                return;
            }
            this.actual.onSuccess(object0);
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

    final ObservableSource source;

    public ObservableSingleMaybe(ObservableSource observableSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

