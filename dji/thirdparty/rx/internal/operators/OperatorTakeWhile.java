package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;

public final class OperatorTakeWhile implements Operator {
    final Func2 predicate;

    public OperatorTakeWhile(Func1 func10) {

        class dji.thirdparty.rx.internal.operators.OperatorTakeWhile.1 implements Func2 {
            final Func1 val$underlying;

            dji.thirdparty.rx.internal.operators.OperatorTakeWhile.1(Func1 func10) {
                this.val$underlying = func10;
                super();
            }

            public Boolean call(Object object0, Integer integer0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }
        }

    }

    public OperatorTakeWhile(Func2 func20) {
        this.predicate = func20;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorTakeWhile.2 extends Subscriber {
            private int counter;
            private boolean done;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OperatorTakeWhile.2(Subscriber subscriber0, boolean z, Subscriber subscriber1) {
                OperatorTakeWhile.this = operatorTakeWhile0;
                this.val$subscriber = subscriber1;
                super(subscriber0, z);
                this.counter = 0;
                this.done = false;
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                if(!this.done) {
                    this.val$subscriber.onError(throwable0);
                }
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                try {
                    int v = this.counter;
                    this.counter = v + 1;
                    boolean z = ((Boolean)OperatorTakeWhile.this.predicate.call(object0, Integer.valueOf(v))).booleanValue();
                }
                catch(Throwable throwable0) {
                    this.done = true;
                    Exceptions.throwOrReport(throwable0, this.val$subscriber, object0);
                    this.unsubscribe();
                    return;
                }
                if(z) {
                    this.val$subscriber.onNext(object0);
                    return;
                }
                this.done = true;
                this.val$subscriber.onCompleted();
                this.unsubscribe();
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

