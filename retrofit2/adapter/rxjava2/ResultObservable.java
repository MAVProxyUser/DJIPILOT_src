package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

final class ResultObservable extends Observable {
    static class ResultObserver implements Observer {
        private final Observer observer;

        ResultObserver(Observer observer0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            try {
                Result result0 = Result.error(throwable0);
                this.observer.onNext(result0);
            }
            catch(Throwable throwable1) {
                try {
                    this.observer.onError(throwable1);
                }
                catch(Throwable throwable2) {
                    Exceptions.throwIfFatal(throwable2);
                    RxJavaPlugins.onError(new CompositeException(new Throwable[]{throwable1, throwable2}));
                }
                return;
            }
            this.observer.onComplete();
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        public void onNext(Response response0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            this.observer.onSubscribe(disposable0);
        }
    }

    private final Observable upstream;

    ResultObservable(Observable observable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

