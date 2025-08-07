package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Func3;
import dji.thirdparty.rx.functions.Func4;
import dji.thirdparty.rx.internal.producers.ProducerArbiter;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import dji.thirdparty.rx.subscriptions.SerialSubscription;

class OperatorTimeoutBase implements Operator {
    interface FirstTimeoutStub extends Func3 {
    }

    interface TimeoutStub extends Func4 {
    }

    static final class TimeoutSubscriber extends Subscriber {
        long actual;
        final ProducerArbiter arbiter;
        final Worker inner;
        final Observable other;
        final SerialSubscription serial;
        final SerializedSubscriber serializedSubscriber;
        boolean terminated;
        final TimeoutStub timeoutStub;

        TimeoutSubscriber(SerializedSubscriber serializedSubscriber0, TimeoutStub operatorTimeoutBase$TimeoutStub0, SerialSubscription serialSubscription0, Observable observable0, Worker scheduler$Worker0) {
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

        public void onTimeout(long v) {

            class dji.thirdparty.rx.internal.operators.OperatorTimeoutBase.TimeoutSubscriber.1 extends Subscriber {
                dji.thirdparty.rx.internal.operators.OperatorTimeoutBase.TimeoutSubscriber.1(TimeoutSubscriber operatorTimeoutBase$TimeoutSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onCompleted() {
                    TimeoutSubscriber.this.serializedSubscriber.onCompleted();
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onError(Throwable throwable0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onNext(Object object0) {
                }

                @Override  // dji.thirdparty.rx.Subscriber
                public void setProducer(Producer producer0) {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }
    }

    final FirstTimeoutStub firstTimeoutStub;
    final Observable other;
    final Scheduler scheduler;
    final TimeoutStub timeoutStub;

    OperatorTimeoutBase(FirstTimeoutStub operatorTimeoutBase$FirstTimeoutStub0, TimeoutStub operatorTimeoutBase$TimeoutStub0, Observable observable0, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
        Worker scheduler$Worker0 = this.scheduler.createWorker();
        subscriber0.add(scheduler$Worker0);
        SerializedSubscriber serializedSubscriber0 = new SerializedSubscriber(subscriber0);
        SerialSubscription serialSubscription0 = new SerialSubscription();
        serializedSubscriber0.add(serialSubscription0);
        Subscriber subscriber1 = new TimeoutSubscriber(serializedSubscriber0, this.timeoutStub, serialSubscription0, this.other, scheduler$Worker0);
        serializedSubscriber0.add(subscriber1);
        serializedSubscriber0.setProducer(subscriber1.arbiter);
        serialSubscription0.set(((Subscription)this.firstTimeoutStub.call(subscriber1, Long.valueOf(0L), scheduler$Worker0)));
        return subscriber1;
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

