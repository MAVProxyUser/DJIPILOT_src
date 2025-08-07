package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.disposables.ObserverFullArbiter;
import dji.thirdparty.io.reactivex.internal.observers.FullArbiterObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTimeoutTimed extends AbstractObservableWithUpstream {
    static final class TimeoutTimedObserver extends AtomicReference implements Observer, Disposable {
        final Observer actual;
        volatile boolean done;
        volatile long index;
        Disposable s;
        private static final long serialVersionUID;
        final long timeout;
        final TimeUnit unit;
        final Worker worker;

        TimeoutTimedObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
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
            if(this.done) {
                return;
            }
            long v = this.index + 1L;
            this.index = v;
            this.actual.onNext(object0);
            this.scheduleTimeout(v);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        void scheduleTimeout(long v) {

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutTimedObserver.1 implements Runnable {
                final long val$idx;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutTimedObserver.1(TimeoutTimedObserver observableTimeoutTimed$TimeoutTimedObserver0, long v) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    static final class TimeoutTimedOtherObserver extends AtomicReference implements Observer, Disposable {
        final Observer actual;
        final ObserverFullArbiter arbiter;
        volatile boolean done;
        volatile long index;
        final ObservableSource other;
        Disposable s;
        private static final long serialVersionUID;
        final long timeout;
        final TimeUnit unit;
        final Worker worker;

        TimeoutTimedOtherObserver(Observer observer0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, ObservableSource observableSource0) {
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

        void scheduleTimeout(long v) {

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutTimedOtherObserver.1 implements Runnable {
                final long val$idx;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutTimedOtherObserver.1(TimeoutTimedOtherObserver observableTimeoutTimed$TimeoutTimedOtherObserver0, long v) {
                }

                @Override
                public void run() {
                    if(this.val$idx == TimeoutTimedOtherObserver.this.index) {
                        TimeoutTimedOtherObserver.this.done = true;
                        TimeoutTimedOtherObserver.this.s.dispose();
                        DisposableHelper.dispose(TimeoutTimedOtherObserver.this);
                        TimeoutTimedOtherObserver.this.subscribeNext();
                        TimeoutTimedOtherObserver.this.worker.dispose();
                    }
                }
            }

        }

        void subscribeNext() {
            FullArbiterObserver fullArbiterObserver0 = new FullArbiterObserver(this.arbiter);
            this.other.subscribe(fullArbiterObserver0);
        }
    }

    static final Disposable NEW_TIMER;
    final ObservableSource other;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    static {
        ObservableTimeoutTimed.NEW_TIMER = new Disposable() {
            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }
        };
    }

    public ObservableTimeoutTimed(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, ObservableSource observableSource1) {
        super(observableSource0);
        this.timeout = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.other = observableSource1;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

