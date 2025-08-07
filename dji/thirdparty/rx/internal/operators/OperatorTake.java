package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorTake implements Operator {
    final int limit;

    public OperatorTake(int v) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorTake.1 extends Subscriber {
            boolean completed;
            int count;
            final Subscriber val$child;

            dji.thirdparty.rx.internal.operators.OperatorTake.1(OperatorTake operatorTake0, Subscriber subscriber0) {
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
            public void setProducer(Producer producer0) {

                class dji.thirdparty.rx.internal.operators.OperatorTake.1.1 implements Producer {
                    final AtomicLong requested;
                    final Producer val$producer;

                    dji.thirdparty.rx.internal.operators.OperatorTake.1.1(dji.thirdparty.rx.internal.operators.OperatorTake.1 operatorTake$10, Producer producer0) {
                    }

                    @Override  // dji.thirdparty.rx.Producer
                    public void request(long v) {
                    }
                }

            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

