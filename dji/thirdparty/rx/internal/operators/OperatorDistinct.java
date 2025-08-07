package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import java.util.Set;

public final class OperatorDistinct implements Operator {
    static class Holder {
        static final OperatorDistinct INSTANCE;

        static {
        }
    }

    final Func1 keySelector;

    public OperatorDistinct(Func1 func10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDistinct.1 extends Subscriber {
            Set keyMemory;
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorDistinct.1(OperatorDistinct operatorDistinct0, Subscriber subscriber0, Subscriber subscriber1) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                Object object1 = OperatorDistinct.this.keySelector.call(object0);
                if(this.keyMemory.add(object1)) {
                    this.val$child.onNext(object0);
                    return;
                }
                this.request(1L);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorDistinct instance() {
    }
}

