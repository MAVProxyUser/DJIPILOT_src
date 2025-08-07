package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;

public final class OperatorSubscribeOn implements OnSubscribe {
    final Scheduler scheduler;
    final Observable source;

    public OperatorSubscribeOn(Observable observable0, Scheduler scheduler0) {
    }

    public void call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1 implements Action0 {
            final Worker val$inner;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1(OperatorSubscribeOn operatorSubscribeOn0, Subscriber subscriber0, Worker scheduler$Worker0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {

                class dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1 extends Subscriber {
                    final Thread val$t;

                    dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1(Subscriber subscriber0, Thread thread0) {
                        dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.this = operatorSubscribeOn$10;
                        this.val$t = thread0;
                        super(subscriber0);
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onCompleted() {
                        try {
                            dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.this.val$subscriber.onCompleted();
                        }
                        catch(Throwable throwable0) {
                            dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.this.val$inner.unsubscribe();
                            throw throwable0;
                        }
                        dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.this.val$inner.unsubscribe();
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onNext(Object object0) {
                    }

                    @Override  // dji.thirdparty.rx.Subscriber
                    public void setProducer(Producer producer0) {

                        class dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1.1 implements Producer {
                            final Producer val$p;

                            dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1.1(dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1 operatorSubscribeOn$1$10, Producer producer0) {
                            }

                            @Override  // dji.thirdparty.rx.Producer
                            public void request(long v) {

                                class dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1.1.1 implements Action0 {
                                    final long val$n;

                                    dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1.1.1(dji.thirdparty.rx.internal.operators.OperatorSubscribeOn.1.1.1 operatorSubscribeOn$1$1$10, long v) {
                                    }

                                    @Override  // dji.thirdparty.rx.functions.Action0
                                    public void call() {
                                    }
                                }

                            }
                        }

                    }
                }

            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

