package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class ObservableToList extends AbstractObservableWithUpstream {
    static final class ToListObserver implements Observer, Disposable {
        final Observer actual;
        Collection collection;
        Disposable s;

        ToListObserver(Observer observer0, Collection collection0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            Collection collection0 = this.collection;
            this.collection = null;
            this.actual.onNext(collection0);
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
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

    final Callable collectionSupplier;

    public ObservableToList(ObservableSource observableSource0, int v) {
    }

    public ObservableToList(ObservableSource observableSource0, Callable callable0) {
        super(observableSource0);
        this.collectionSupplier = callable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

