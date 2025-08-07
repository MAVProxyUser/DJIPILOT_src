package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action1;
import java.util.concurrent.atomic.AtomicLong;

public class OperatorOnBackpressureDrop implements Operator {
    static final class Holder {
        static final OperatorOnBackpressureDrop INSTANCE;

        static {
        }
    }

    final Action1 onDrop;

    OperatorOnBackpressureDrop() {
        this(null);
    }

    public OperatorOnBackpressureDrop(Action1 action10) {
        this.onDrop = action10;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorOnBackpressureDrop.1 implements Producer {
            final AtomicLong val$requested;

            dji.thirdparty.rx.internal.operators.OperatorOnBackpressureDrop.1(AtomicLong atomicLong0) {
                OperatorOnBackpressureDrop.this = operatorOnBackpressureDrop0;
                this.val$requested = atomicLong0;
                super();
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
                BackpressureUtils.getAndAddRequest(this.val$requested, v);
            }
        }


        class dji.thirdparty.rx.internal.operators.OperatorOnBackpressureDrop.2 extends Subscriber {
            final Subscriber val$child;
            final AtomicLong val$requested;

            dji.thirdparty.rx.internal.operators.OperatorOnBackpressureDrop.2(OperatorOnBackpressureDrop operatorOnBackpressureDrop0, Subscriber subscriber0, Subscriber subscriber1, AtomicLong atomicLong0) {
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

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }

    public static OperatorOnBackpressureDrop instance() {
    }
}

