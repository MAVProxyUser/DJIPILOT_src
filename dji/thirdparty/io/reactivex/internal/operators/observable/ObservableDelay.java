package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;

public final class ObservableDelay extends AbstractObservableWithUpstream {
    static final class DelayObserver implements Observer, Disposable {
        final Observer actual;
        final long delay;
        final boolean delayError;
        Disposable s;
        final TimeUnit unit;
        final Worker w;

        DelayObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelay.DelayObserver.3 observableDelay$DelayObserver$30 = new Runnable() {
                @Override
                public void run() {
                }
            };
            this.w.schedule(observableDelay$DelayObserver$30, this.delay, this.unit);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelay.DelayObserver.2 implements Runnable {
                final Throwable val$t;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelay.DelayObserver.2(Throwable throwable0) {
                    DelayObserver.this = observableDelay$DelayObserver0;
                    this.val$t = throwable0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelay.DelayObserver.1 implements Runnable {
                final Object val$t;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDelay.DelayObserver.1(DelayObserver observableDelay$DelayObserver0, Object object0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final long delay;
    final boolean delayError;
    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableDelay(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        Observer observer1 = this.delayError ? observer0 : new SerializedObserver(observer0);
        Worker scheduler$Worker0 = this.scheduler.createWorker();
        this.source.subscribe(new DelayObserver(observer1, this.delay, this.unit, scheduler$Worker0, this.delayError));
    }
}

