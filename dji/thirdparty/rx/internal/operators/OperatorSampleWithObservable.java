package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorSampleWithObservable implements Operator {
    static final Object EMPTY_TOKEN;
    final Observable sampler;

    static {
    }

    public OperatorSampleWithObservable(Observable observable0) {
        this.sampler = observable0;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorSampleWithObservable.1 extends Subscriber {
            final AtomicReference val$main;
            final SerializedSubscriber val$s;
            final AtomicReference val$value;

            dji.thirdparty.rx.internal.operators.OperatorSampleWithObservable.1(AtomicReference atomicReference0, SerializedSubscriber serializedSubscriber0, AtomicReference atomicReference1) {
                OperatorSampleWithObservable.this = operatorSampleWithObservable0;
                this.val$value = atomicReference0;
                this.val$s = serializedSubscriber0;
                this.val$main = atomicReference1;
                super();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                Object object1 = this.val$value.getAndSet(OperatorSampleWithObservable.EMPTY_TOKEN);
                if(object1 != OperatorSampleWithObservable.EMPTY_TOKEN) {
                    this.val$s.onNext(object1);
                }
            }
        }


        class dji.thirdparty.rx.internal.operators.OperatorSampleWithObservable.2 extends Subscriber {
            final SerializedSubscriber val$s;
            final Subscriber val$samplerSub;
            final AtomicReference val$value;

            dji.thirdparty.rx.internal.operators.OperatorSampleWithObservable.2(OperatorSampleWithObservable operatorSampleWithObservable0, AtomicReference atomicReference0, SerializedSubscriber serializedSubscriber0, Subscriber subscriber0) {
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

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

