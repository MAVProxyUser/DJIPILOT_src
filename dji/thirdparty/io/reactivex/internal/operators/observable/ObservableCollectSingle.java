package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable;
import java.util.concurrent.Callable;

public final class ObservableCollectSingle extends Single implements FuseToObservable {
    static final class CollectObserver implements Observer, Disposable {
        final SingleObserver actual;
        final BiConsumer collector;
        boolean done;
        Disposable s;
        final Object u;

        CollectObserver(SingleObserver singleObserver0, Object object0, BiConsumer biConsumer0) {
            this.actual = singleObserver0;
            this.collector = biConsumer0;
            this.u = object0;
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
    }

    final BiConsumer collector;
    final Callable initialSupplier;
    final ObservableSource source;

    public ObservableCollectSingle(ObservableSource observableSource0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable
    public Observable fuseToObservable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

