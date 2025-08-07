package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import java.util.Deque;
import java.util.concurrent.TimeUnit;

public class OperatorSkipLastTimed implements Operator {
    final Scheduler scheduler;
    final long timeInMillis;

    public OperatorSkipLastTimed(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorSkipLastTimed.1 extends Subscriber {
            private Deque buffer;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OperatorSkipLastTimed.1(OperatorSkipLastTimed operatorSkipLastTimed0, Subscriber subscriber0, Subscriber subscriber1) {
            }

            private void emitItemsOutOfWindow(long v) {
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
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

