package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.Single;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.schedulers.EventLoopsScheduler;

public final class ScalarSynchronousSingle extends Single {
    static final class DirectScheduledEmission implements OnSubscribe {
        private final EventLoopsScheduler es;
        private final Object value;

        DirectScheduledEmission(EventLoopsScheduler eventLoopsScheduler0, Object object0) {
        }

        public void call(SingleSubscriber singleSubscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }

    static final class NormalScheduledEmission implements OnSubscribe {
        private final Scheduler scheduler;
        private final Object value;

        NormalScheduledEmission(Scheduler scheduler0, Object object0) {
            this.scheduler = scheduler0;
            this.value = object0;
        }

        public void call(SingleSubscriber singleSubscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
            this.call(((SingleSubscriber)object0));
        }
    }

    static final class ScalarSynchronousSingleAction implements Action0 {
        private final SingleSubscriber subscriber;
        private final Object value;

        ScalarSynchronousSingleAction(SingleSubscriber singleSubscriber0, Object object0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }
    }

    final Object value;

    protected ScalarSynchronousSingle(Object object0) {

        class dji.thirdparty.rx.internal.util.ScalarSynchronousSingle.1 implements OnSubscribe {
            final Object val$t;

            dji.thirdparty.rx.internal.util.ScalarSynchronousSingle.1(Object object0) {
            }

            public void call(SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((SingleSubscriber)object0));
            }
        }

    }

    public static final ScalarSynchronousSingle create(Object object0) {
    }

    public Object get() {
    }

    public Single scalarFlatMap(Func1 func10) {

        class dji.thirdparty.rx.internal.util.ScalarSynchronousSingle.2 implements OnSubscribe {
            final Func1 val$func;

            dji.thirdparty.rx.internal.util.ScalarSynchronousSingle.2(Func1 func10) {
                ScalarSynchronousSingle.this = scalarSynchronousSingle0;
                this.val$func = func10;
                super();
            }

            public void call(SingleSubscriber singleSubscriber0) {

                class dji.thirdparty.rx.internal.util.ScalarSynchronousSingle.2.1 extends Subscriber {
                    final SingleSubscriber val$child;

                    dji.thirdparty.rx.internal.util.ScalarSynchronousSingle.2.1(dji.thirdparty.rx.internal.util.ScalarSynchronousSingle.2 scalarSynchronousSingle$20, SingleSubscriber singleSubscriber0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onNext(Object object0) {
                        this.val$child.onSuccess(object0);
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public Single scalarScheduleOn(Scheduler scheduler0) {
    }
}

