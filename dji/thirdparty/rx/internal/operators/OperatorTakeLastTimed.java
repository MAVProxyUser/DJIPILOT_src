package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorTakeLastTimed implements Operator {
    static final class TakeLastTimedSubscriber extends Subscriber implements Func1 {
        final Subscriber actual;
        final long ageMillis;
        final int count;
        final NotificationLite nl;
        final ArrayDeque queue;
        final ArrayDeque queueTimes;
        final AtomicLong requested;
        final Scheduler scheduler;

        public TakeLastTimedSubscriber(Subscriber subscriber0, int v, long v1, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }

        protected void evictOld(long v) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void requestMore(long v) {
        }
    }

    final long ageMillis;
    final int count;
    final Scheduler scheduler;

    public OperatorTakeLastTimed(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public OperatorTakeLastTimed(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorTakeLastTimed.1 implements Producer {
            final TakeLastTimedSubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OperatorTakeLastTimed.1(OperatorTakeLastTimed operatorTakeLastTimed0, TakeLastTimedSubscriber operatorTakeLastTimed$TakeLastTimedSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
                this.val$parent.requestMore(v);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

