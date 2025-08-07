package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable;

public final class ObservableElementAtSingle extends Single implements FuseToObservable {
    static final class ElementAtObserver implements Observer, Disposable {
        final SingleObserver actual;
        long count;
        final Object defaultValue;
        boolean done;
        final long index;
        Disposable s;

        ElementAtObserver(SingleObserver singleObserver0, long v, Object object0) {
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
            if(this.done) {
                return;
            }
            long v = this.count;
            if(v == this.index) {
                this.done = true;
                this.s.dispose();
                this.actual.onSuccess(object0);
                return;
            }
            this.count = v + 1L;
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                this.actual.onSubscribe(this);
            }
        }
    }

    final Object defaultValue;
    final long index;
    final ObservableSource source;

    public ObservableElementAtSingle(ObservableSource observableSource0, long v, Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable
    public Observable fuseToObservable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        ElementAtObserver observableElementAtSingle$ElementAtObserver0 = new ElementAtObserver(singleObserver0, this.index, this.defaultValue);
        this.source.subscribe(observableElementAtSingle$ElementAtObserver0);
    }
}

