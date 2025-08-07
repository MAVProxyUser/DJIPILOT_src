package com.dji.industry.pilot.proxy.rx.transform;

import dji.thirdparty.rx.Subscriber;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public class ThirdPartyV1ObservableToV2Observable extends Observable {
    static final class ObservableSubscriber extends Subscriber implements Disposable {
        boolean done;
        final Observer gnD;

        ObservableSubscriber(Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.isUnsubscribed();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.gnD.onComplete();
            this.unsubscribe();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }
    }

    private dji.thirdparty.rx.Observable gnC;

    public ThirdPartyV1ObservableToV2Observable(dji.thirdparty.rx.Observable observable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

