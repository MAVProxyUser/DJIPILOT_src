package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subscriptions.Subscriptions;

public class OperatorTimeoutWithSelector extends OperatorTimeoutBase {
    public OperatorTimeoutWithSelector(Func0 func00, Func1 func10, Observable observable0) {

        class dji.thirdparty.rx.internal.operators.OperatorTimeoutWithSelector.1 implements FirstTimeoutStub {
            final Func0 val$firstTimeoutSelector;

            dji.thirdparty.rx.internal.operators.OperatorTimeoutWithSelector.1(Func0 func00) {
                this.val$firstTimeoutSelector = func00;
                super();
            }

            public Subscription call(TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0, Long long0, Worker scheduler$Worker0) {

                class dji.thirdparty.rx.internal.operators.OperatorTimeoutWithSelector.1.1 extends Subscriber {
                    final Long val$seqId;
                    final TimeoutSubscriber val$timeoutSubscriber;

                    dji.thirdparty.rx.internal.operators.OperatorTimeoutWithSelector.1.1(dji.thirdparty.rx.internal.operators.OperatorTimeoutWithSelector.1 operatorTimeoutWithSelector$10, TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0, Long long0) {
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

            @Override  // dji.thirdparty.rx.functions.Func3
            public Object call(Object object0, Object object1, Object object2) {
            }
        }


        class dji.thirdparty.rx.internal.operators.OperatorTimeoutWithSelector.2 implements TimeoutStub {
            final Func1 val$timeoutSelector;

            dji.thirdparty.rx.internal.operators.OperatorTimeoutWithSelector.2(Func1 func10) {
                this.val$timeoutSelector = func10;
                super();
            }

            public Subscription call(TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0, Long long0, Object object0, Worker scheduler$Worker0) {
                try {
                    return ((Observable)this.val$timeoutSelector.call(object0)).unsafeSubscribe(new Subscriber(operatorTimeoutBase$TimeoutSubscriber0, long0) {
                        final Long val$seqId;
                        final TimeoutSubscriber val$timeoutSubscriber;

                        @Override  // dji.thirdparty.rx.Observer
                        public void onCompleted() {
                        }

                        @Override  // dji.thirdparty.rx.Observer
                        public void onError(Throwable throwable0) {
                        }

                        @Override  // dji.thirdparty.rx.Observer
                        public void onNext(Object object0) {
                        }
                    });
                }
                catch(Throwable throwable0) {
                    Exceptions.throwOrReport(throwable0, operatorTimeoutBase$TimeoutSubscriber0);
                    return Subscriptions.unsubscribed();
                }
            }

            @Override  // dji.thirdparty.rx.functions.Func4
            public Object call(Object object0, Object object1, Object object2, Object object3) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.internal.operators.OperatorTimeoutBase
    public Subscriber call(Subscriber subscriber0) {
    }
}

