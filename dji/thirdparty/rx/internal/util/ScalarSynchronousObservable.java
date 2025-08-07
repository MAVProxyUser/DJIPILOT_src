package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.producers.SingleProducer;
import dji.thirdparty.rx.internal.schedulers.EventLoopsScheduler;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ScalarSynchronousObservable extends Observable {
    static final class ScalarAsyncOnSubscribe implements OnSubscribe {
        final Func1 onSchedule;
        final Object value;

        ScalarAsyncOnSubscribe(Object object0, Func1 func10) {
            this.value = object0;
            this.onSchedule = func10;
        }

        public void call(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }

    static final class ScalarAsyncProducer extends AtomicBoolean implements Producer, Action0 {
        final Subscriber actual;
        final Func1 onSchedule;
        private static final long serialVersionUID;
        final Object value;

        public ScalarAsyncProducer(Subscriber subscriber0, Object object0, Func1 func10) {
            this.actual = subscriber0;
            this.value = object0;
            this.onSchedule = func10;
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        @Override
        public String toString() {
        }
    }

    static final class WeakSingleProducer implements Producer {
        final Subscriber actual;
        boolean once;
        final Object value;

        public WeakSingleProducer(Subscriber subscriber0, Object object0) {
            this.actual = subscriber0;
            this.value = object0;
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
            if(this.once) {
                return;
            }
            int v1 = Long.compare(v, 0L);
            if(v1 >= 0) {
                if(v1 != 0) {
                    this.once = true;
                    Subscriber subscriber0 = this.actual;
                    if(subscriber0.isUnsubscribed()) {
                        return;
                    }
                    Object object0 = this.value;
                    try {
                        subscriber0.onNext(object0);
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwOrReport(throwable0, subscriber0, object0);
                        return;
                    }
                    if(subscriber0.isUnsubscribed()) {
                        return;
                    }
                    subscriber0.onCompleted();
                    return;
                }
                return;
            }
            throw new IllegalStateException("n >= required but it was " + v);
        }
    }

    static final boolean STRONG_MODE;
    final Object t;

    static {
    }

    protected ScalarSynchronousObservable(Object object0) {

        class dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.1 implements OnSubscribe {
            final Object val$t;

            dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.1(Object object0) {
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static ScalarSynchronousObservable create(Object object0) {
    }

    static Producer createProducer(Subscriber subscriber0, Object object0) {
        return ScalarSynchronousObservable.STRONG_MODE ? new SingleProducer(subscriber0, object0) : new WeakSingleProducer(subscriber0, object0);
    }

    public Object get() {
    }

    public Observable scalarFlatMap(Func1 func10) {

        class dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.4 implements OnSubscribe {
            final Func1 val$func;

            dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.4(ScalarSynchronousObservable scalarSynchronousObservable0, Func1 func10) {
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public Observable scalarScheduleOn(Scheduler scheduler0) {

        class dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.2 implements Func1 {
            final EventLoopsScheduler val$els;

            dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.2(ScalarSynchronousObservable scalarSynchronousObservable0, EventLoopsScheduler eventLoopsScheduler0) {
            }

            public Subscription call(Action0 action00) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }


        class dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.3 implements Func1 {
            final Scheduler val$scheduler;

            dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.3(ScalarSynchronousObservable scalarSynchronousObservable0, Scheduler scheduler0) {
            }

            public Subscription call(Action0 action00) {

                class dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.3.1 implements Action0 {
                    final Action0 val$a;
                    final Worker val$w;

                    dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.3.1(dji.thirdparty.rx.internal.util.ScalarSynchronousObservable.3 scalarSynchronousObservable$30, Action0 action00, Worker scheduler$Worker0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }
}

