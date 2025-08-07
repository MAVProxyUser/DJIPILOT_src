package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func2;
import java.util.Iterator;

public final class OperatorZipIterable implements Operator {
    final Iterable iterable;
    final Func2 zipFunction;

    public OperatorZipIterable(Iterable iterable0, Func2 func20) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorZipIterable.1 extends Subscriber {
            boolean done;
            final Iterator val$iterator;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OperatorZipIterable.1(Subscriber subscriber0, Subscriber subscriber1, Iterator iterator0) {
                OperatorZipIterable.this = operatorZipIterable0;
                this.val$subscriber = subscriber1;
                this.val$iterator = iterator0;
                super(subscriber0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                if(this.done) {
                    return;
                }
                this.done = true;
                this.val$subscriber.onCompleted();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                if(this.done) {
                    return;
                }
                try {
                    Object object1 = this.val$iterator.next();
                    Object object2 = OperatorZipIterable.this.zipFunction.call(object0, object1);
                    this.val$subscriber.onNext(object2);
                    if(!this.val$iterator.hasNext()) {
                        this.onCompleted();
                        return;
                    }
                }
                catch(Throwable throwable0) {
                    Exceptions.throwOrReport(throwable0, this);
                    return;
                }
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

