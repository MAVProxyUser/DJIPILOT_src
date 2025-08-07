package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public final class ObservableTimeInterval extends AbstractObservableWithUpstream {
    static final class TimeIntervalObserver implements Observer, Disposable {
        final Observer actual;
        long lastTime;
        Disposable s;
        final Scheduler scheduler;
        final TimeUnit unit;

        TimeIntervalObserver(Observer observer0, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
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
    }

    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableTimeInterval(ObservableSource observableSource0, TimeUnit timeUnit0, Scheduler scheduler0) {
        super(observableSource0);
        this.scheduler = scheduler0;
        this.unit = timeUnit0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

