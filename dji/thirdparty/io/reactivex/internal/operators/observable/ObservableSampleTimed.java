package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSampleTimed extends AbstractObservableWithUpstream {
    static final class SampleTimedObserver extends AtomicReference implements Observer, Disposable, Runnable {
        final Observer actual;
        final long period;
        Disposable s;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final AtomicReference timer;
        final TimeUnit unit;

        SampleTimedObserver(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
            this.timer = new AtomicReference();
            this.actual = observer0;
            this.period = v;
            this.unit = timeUnit0;
            this.scheduler = scheduler0;
        }

        void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelTimer();
            this.s.dispose();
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

        @Override
        public void run() {
        }
    }

    final long period;
    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableSampleTimed(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

