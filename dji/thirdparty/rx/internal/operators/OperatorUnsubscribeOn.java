package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subscriptions.Subscriptions;

public class OperatorUnsubscribeOn implements Operator {
    final Scheduler scheduler;

    public OperatorUnsubscribeOn(Scheduler scheduler0) {
        this.scheduler = scheduler0;
    }

    public Subscriber call(Subscriber subscriber0) {
        Subscriber subscriber1 = new Subscriber(subscriber0) {
            final Subscriber val$subscriber;

            {
                OperatorUnsubscribeOn.this = operatorUnsubscribeOn0;
                this.val$subscriber = subscriber0;
                super();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                this.val$subscriber.onError(throwable0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        };
        subscriber0.add(Subscriptions.create(new Action0(subscriber1) {
            final Subscriber val$parent;

            {
                OperatorUnsubscribeOn.this = operatorUnsubscribeOn0;
                this.val$parent = subscriber0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                Worker scheduler$Worker0 = OperatorUnsubscribeOn.this.scheduler.createWorker();
                scheduler$Worker0.schedule(new Action0(scheduler$Worker0) {
                    final Worker val$inner;

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                });
            }
        }));
        return subscriber1;
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

