package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableUnsubscribeOn extends AbstractObservableWithUpstream {
    static final class UnsubscribeObserver extends AtomicBoolean implements Observer, Disposable {
        final Observer actual;
        Disposable s;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        UnsubscribeObserver(Observer observer0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableUnsubscribeOn.UnsubscribeObserver.1 implements Runnable {
                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableUnsubscribeOn.UnsubscribeObserver.1(UnsubscribeObserver observableUnsubscribeOn$UnsubscribeObserver0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(!this.get()) {
                this.actual.onComplete();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.get()) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Scheduler scheduler;

    public ObservableUnsubscribeOn(ObservableSource observableSource0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new UnsubscribeObserver(observer0, this.scheduler));
    }
}

