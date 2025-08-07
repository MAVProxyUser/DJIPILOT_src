package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.internal.producers.ProducerArbiter;
import dji.thirdparty.rx.subscriptions.SerialSubscription;

public final class OperatorSwitchIfEmpty implements Operator {
    static final class AlternateSubscriber extends Subscriber {
        private final ProducerArbiter arbiter;
        private final Subscriber child;

        AlternateSubscriber(Subscriber subscriber0, ProducerArbiter producerArbiter0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            this.child.onError(throwable0);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }
    }

    static final class ParentSubscriber extends Subscriber {
        private final Observable alternate;
        private final ProducerArbiter arbiter;
        private final Subscriber child;
        private boolean empty;
        private final SerialSubscription ssub;

        ParentSubscriber(Subscriber subscriber0, SerialSubscription serialSubscription0, ProducerArbiter producerArbiter0, Observable observable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            this.child.onError(throwable0);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
            this.empty = false;
            this.child.onNext(object0);
            this.arbiter.produced(1L);
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }

        private void subscribeToAlternate() {
        }
    }

    private final Observable alternate;

    public OperatorSwitchIfEmpty(Observable observable0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

