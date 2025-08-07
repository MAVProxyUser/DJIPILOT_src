package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;

public final class OperatorTimeout extends OperatorTimeoutBase {
    public OperatorTimeout(long v, TimeUnit timeUnit0, Observable observable0, Scheduler scheduler0) {

        class dji.thirdparty.rx.internal.operators.OperatorTimeout.1 implements FirstTimeoutStub {
            final TimeUnit val$timeUnit;
            final long val$timeout;

            dji.thirdparty.rx.internal.operators.OperatorTimeout.1(long v, TimeUnit timeUnit0) {
            }

            public Subscription call(TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0, Long long0, Worker scheduler$Worker0) {

                class dji.thirdparty.rx.internal.operators.OperatorTimeout.1.1 implements Action0 {
                    final Long val$seqId;
                    final TimeoutSubscriber val$timeoutSubscriber;

                    dji.thirdparty.rx.internal.operators.OperatorTimeout.1.1(dji.thirdparty.rx.internal.operators.OperatorTimeout.1 operatorTimeout$10, TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0, Long long0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Func3
            public Object call(Object object0, Object object1, Object object2) {
            }
        }


        class dji.thirdparty.rx.internal.operators.OperatorTimeout.2 implements TimeoutStub {
            final TimeUnit val$timeUnit;
            final long val$timeout;

            dji.thirdparty.rx.internal.operators.OperatorTimeout.2(long v, TimeUnit timeUnit0) {
                this.val$timeout = v;
                this.val$timeUnit = timeUnit0;
                super();
            }

            public Subscription call(TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0, Long long0, Object object0, Worker scheduler$Worker0) {

                class dji.thirdparty.rx.internal.operators.OperatorTimeout.2.1 implements Action0 {
                    final Long val$seqId;
                    final TimeoutSubscriber val$timeoutSubscriber;

                    dji.thirdparty.rx.internal.operators.OperatorTimeout.2.1(dji.thirdparty.rx.internal.operators.OperatorTimeout.2 operatorTimeout$20, TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0, Long long0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Func4
            public Object call(Object object0, Object object1, Object object2, Object object3) {
                return this.call(((TimeoutSubscriber)object0), ((Long)object1), object2, ((Worker)object3));
            }
        }

    }

    @Override  // dji.thirdparty.rx.internal.operators.OperatorTimeoutBase
    public Subscriber call(Subscriber subscriber0) {
    }
}

