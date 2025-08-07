package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public final class CompletableToObservable extends Observable {
    static final class ObserverCompletableObserver implements CompletableObserver {
        private final Observer observer;

        ObserverCompletableObserver(Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
            this.observer.onSubscribe(disposable0);
        }
    }

    final CompletableSource source;

    public CompletableToObservable(CompletableSource completableSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        ObserverCompletableObserver completableToObservable$ObserverCompletableObserver0 = new ObserverCompletableObserver(observer0);
        this.source.subscribe(completableToObservable$ObserverCompletableObserver0);
    }
}

