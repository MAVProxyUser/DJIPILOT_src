package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;

public final class ObservableDelaySubscriptionOther extends Observable {
    final ObservableSource main;
    final ObservableSource other;

    public ObservableDelaySubscriptionOther(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelaySubscriptionOther.1 implements Observer {
            boolean done;
            final Observer val$child;
            final SequentialDisposable val$serial;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelaySubscriptionOther.1(ObservableDelaySubscriptionOther observableDelaySubscriptionOther0, SequentialDisposable sequentialDisposable0, Observer observer0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onComplete() {

                class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelaySubscriptionOther.1.1 implements Observer {
                    dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelaySubscriptionOther.1.1() {
                        dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelaySubscriptionOther.1.this = observableDelaySubscriptionOther$10;
                        super();
                    }

                    @Override  // dji.thirdparty.io.reactivex.Observer
                    public void onComplete() {
                    }

                    @Override  // dji.thirdparty.io.reactivex.Observer
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.io.reactivex.Observer
                    public void onNext(Object object0) {
                        dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelaySubscriptionOther.1.this.val$child.onNext(object0);
                    }

                    @Override  // dji.thirdparty.io.reactivex.Observer
                    public void onSubscribe(Disposable disposable0) {
                        dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelaySubscriptionOther.1.this.val$serial.update(disposable0);
                    }
                }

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

    }
}

