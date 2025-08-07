package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.TimeUnit;

public final class OperatorDelay implements Operator {
    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    public OperatorDelay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDelay.1 extends Subscriber {
            boolean done;
            final Subscriber val$child;
            final Worker val$worker;

            dji.thirdparty.rx.internal.operators.OperatorDelay.1(Subscriber subscriber0, Worker scheduler$Worker0, Subscriber subscriber1) {
                OperatorDelay.this = operatorDelay0;
                this.val$worker = scheduler$Worker0;
                this.val$child = subscriber1;
                super(subscriber0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                dji.thirdparty.rx.internal.operators.OperatorDelay.1.1 operatorDelay$1$10 = new Action0() {
                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                };
                this.val$worker.schedule(operatorDelay$1$10, OperatorDelay.this.delay, OperatorDelay.this.unit);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {

                class dji.thirdparty.rx.internal.operators.OperatorDelay.1.2 implements Action0 {
                    final Throwable val$e;

                    dji.thirdparty.rx.internal.operators.OperatorDelay.1.2(dji.thirdparty.rx.internal.operators.OperatorDelay.1 operatorDelay$10, Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {

                class dji.thirdparty.rx.internal.operators.OperatorDelay.1.3 implements Action0 {
                    final Object val$t;

                    dji.thirdparty.rx.internal.operators.OperatorDelay.1.3(dji.thirdparty.rx.internal.operators.OperatorDelay.1 operatorDelay$10, Object object0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                        if(!dji.thirdparty.rx.internal.operators.OperatorDelay.1.this.done) {
                            dji.thirdparty.rx.internal.operators.OperatorDelay.1.this.val$child.onNext(this.val$t);
                        }
                    }
                }

            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

