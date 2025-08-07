package dji.thirdparty.retrofit2.adapter.rxjava2;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.retrofit2.Response;

final class BodyObservable extends Observable {
    static class BodyObserver implements Observer {
        private final Observer observer;
        private boolean terminated;

        BodyObserver(Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(!this.terminated) {
                this.observer.onComplete();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Response response0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    private final Observable upstream;

    BodyObservable(Observable observable0) {
        this.upstream = observable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

