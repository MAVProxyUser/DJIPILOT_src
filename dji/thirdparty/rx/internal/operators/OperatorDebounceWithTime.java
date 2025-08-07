package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.concurrent.TimeUnit;

public final class OperatorDebounceWithTime implements Operator {
    static final class DebounceState {
        boolean emitting;
        boolean hasValue;
        int index;
        boolean terminate;
        Object value;

        public void clear() {
        }

        public void emit(int v, Subscriber subscriber0, Subscriber subscriber1) {
        }

        public void emitAndComplete(Subscriber subscriber0, Subscriber subscriber1) {
        }

        public int next(Object object0) {
        }
    }

    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public OperatorDebounceWithTime(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDebounceWithTime.1 extends Subscriber {
            final Subscriber self;
            final DebounceState state;
            final SerializedSubscriber val$s;
            final SerialSubscription val$ssub;
            final Worker val$worker;

            dji.thirdparty.rx.internal.operators.OperatorDebounceWithTime.1(Subscriber subscriber0, SerialSubscription serialSubscription0, Worker scheduler$Worker0, SerializedSubscriber serializedSubscriber0) {
                OperatorDebounceWithTime.this = operatorDebounceWithTime0;
                this.val$ssub = serialSubscription0;
                this.val$worker = scheduler$Worker0;
                this.val$s = serializedSubscriber0;
                super(subscriber0);
                this.state = new DebounceState();
                this.self = this;
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {

                class dji.thirdparty.rx.internal.operators.OperatorDebounceWithTime.1.1 implements Action0 {
                    final int val$index;

                    dji.thirdparty.rx.internal.operators.OperatorDebounceWithTime.1.1(int v) {
                        dji.thirdparty.rx.internal.operators.OperatorDebounceWithTime.1.this = operatorDebounceWithTime$10;
                        this.val$index = v;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                }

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
}

