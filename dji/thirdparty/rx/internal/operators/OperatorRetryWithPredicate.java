package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.internal.producers.ProducerArbiter;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class OperatorRetryWithPredicate implements Operator {
    static final class SourceSubscriber extends Subscriber {
        final AtomicInteger attempts;
        final Subscriber child;
        final Worker inner;
        final ProducerArbiter pa;
        final Func2 predicate;
        final SerialSubscription serialSubscription;

        public SourceSubscriber(Subscriber subscriber0, Func2 func20, Worker scheduler$Worker0, SerialSubscription serialSubscription0, ProducerArbiter producerArbiter0) {
            this.attempts = new AtomicInteger();
            this.child = subscriber0;
            this.predicate = func20;
            this.inner = scheduler$Worker0;
            this.serialSubscription = serialSubscription0;
            this.pa = producerArbiter0;
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Observable observable0) {

            class dji.thirdparty.rx.internal.operators.OperatorRetryWithPredicate.SourceSubscriber.1 implements Action0 {
                final Observable val$o;

                dji.thirdparty.rx.internal.operators.OperatorRetryWithPredicate.SourceSubscriber.1(SourceSubscriber operatorRetryWithPredicate$SourceSubscriber0, Observable observable0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {

                    class dji.thirdparty.rx.internal.operators.OperatorRetryWithPredicate.SourceSubscriber.1.1 extends Subscriber {
                        boolean done;
                        final Action0 val$_self;

                        dji.thirdparty.rx.internal.operators.OperatorRetryWithPredicate.SourceSubscriber.1.1(dji.thirdparty.rx.internal.operators.OperatorRetryWithPredicate.SourceSubscriber.1 operatorRetryWithPredicate$SourceSubscriber$10, Action0 action00) {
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
                        }
                    }

                }
            }

        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }
    }

    final Func2 predicate;

    public OperatorRetryWithPredicate(Func2 func20) {
        this.predicate = func20;
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

