package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public final class CompletableFromObservable extends Completable {
    static final class CompletableFromObservableObserver implements Observer {
        final CompletableObserver co;

        CompletableFromObservableObserver(CompletableObserver completableObserver0) {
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
            this.co.onSubscribe(disposable0);
        }
    }

    final ObservableSource observable;

    public CompletableFromObservable(ObservableSource observableSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
        CompletableFromObservableObserver completableFromObservable$CompletableFromObservableObserver0 = new CompletableFromObservableObserver(completableObserver0);
        this.observable.subscribe(completableFromObservable$CompletableFromObservableObserver0);
    }
}

