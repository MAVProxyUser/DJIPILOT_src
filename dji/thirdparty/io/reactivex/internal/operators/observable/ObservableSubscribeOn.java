package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSubscribeOn extends AbstractObservableWithUpstream {
    static final class SubscribeOnObserver extends AtomicReference implements Observer, Disposable {
        final Observer actual;
        final AtomicReference s;
        private static final long serialVersionUID;

        SubscribeOnObserver(Observer observer0) {
            this.actual = observer0;
            this.s = new AtomicReference();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.s);
            DisposableHelper.dispose(this);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
        }

        void setDisposable(Disposable disposable0) {
        }
    }

    final Scheduler scheduler;

    public ObservableSubscribeOn(ObservableSource observableSource0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver0 = new SubscribeOnObserver(observer0);
        observer0.onSubscribe(observableSubscribeOn$SubscribeOnObserver0);
        dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSubscribeOn.1 observableSubscribeOn$10 = new Runnable(observableSubscribeOn$SubscribeOnObserver0) {
            final SubscribeOnObserver val$parent;

            @Override
            public void run() {
            }
        };
        observableSubscribeOn$SubscribeOnObserver0.setDisposable(this.scheduler.scheduleDirect(observableSubscribeOn$10));
    }
}

