package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;

public final class ObservableDelay extends AbstractObservableWithUpstream {
    static final class DelayObserver implements Observer, Disposable {
        final class OnComplete implements Runnable {
            final DelayObserver nlN;

            OnComplete(DelayObserver observableDelay$DelayObserver0) {
            }

            @Override
            public void run() {
            }
        }

        final class OnError implements Runnable {
            final DelayObserver nlN;
            private final Throwable throwable;

            OnError(Throwable throwable0) {
                this.throwable = throwable0;
            }

            @Override
            public void run() {
                try {
                    DelayObserver.this.downstream.onError(this.throwable);
                }
                catch(Throwable throwable0) {
                    DelayObserver.this.nhP.dispose();
                    throw throwable0;
                }
                DelayObserver.this.nhP.dispose();
            }
        }

        final class OnNext implements Runnable {
            final DelayObserver nlN;
            private final Object t;

            OnNext(DelayObserver observableDelay$DelayObserver0, Object object0) {
            }

            @Override
            public void run() {
            }
        }

        final long delay;
        final boolean delayError;
        final Observer downstream;
        final Worker nhP;
        final TimeUnit unit;
        Disposable upstream;

        DelayObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
            this.nhP.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.nhP.isDisposed();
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
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }
    }

    final long delay;
    final boolean delayError;
    final Scheduler scheduler;
    final TimeUnit unit;

    public ObservableDelay(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
        super(observableSource0);
        this.delay = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.delayError = z;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        Observer observer1 = this.delayError ? observer0 : new SerializedObserver(observer0);
        Worker scheduler$Worker0 = this.scheduler.eil();
        this.source.subscribe(new DelayObserver(observer1, this.delay, this.unit, scheduler$Worker0, this.delayError));
    }
}

