package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;

public final class ObservableDelaySubscriptionOther extends Observable {
    final class DelayObserver implements Observer {
        final class OnComplete implements Observer {
            final DelayObserver nlQ;

            OnComplete(DelayObserver observableDelaySubscriptionOther$DelayObserver0) {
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

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final Observer child;
        boolean done;
        final ObservableDelaySubscriptionOther nlP;
        final SequentialDisposable serial;

        DelayObserver(ObservableDelaySubscriptionOther observableDelaySubscriptionOther0, SequentialDisposable sequentialDisposable0, Observer observer0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            this.onComplete();
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ObservableSource nlO;
    final ObservableSource other;

    public ObservableDelaySubscriptionOther(ObservableSource observableSource0, ObservableSource observableSource1) {
        this.nlO = observableSource0;
        this.other = observableSource1;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

