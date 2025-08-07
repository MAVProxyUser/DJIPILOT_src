package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

final class BodyObservable extends Observable {
    static class BodyObserver implements Observer {
        private final Observer observer;
        private boolean terminated;

        BodyObserver(Observer observer0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        public void onNext(Response response0) {
            if(response0.isSuccessful()) {
                this.observer.onNext(response0.body());
                return;
            }
            this.terminated = true;
            HttpException httpException0 = new HttpException(response0);
            try {
                this.observer.onError(httpException0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                RxJavaPlugins.onError(new CompositeException(new Throwable[]{httpException0, throwable0}));
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            this.observer.onSubscribe(disposable0);
        }
    }

    private final Observable upstream;

    BodyObservable(Observable observable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

