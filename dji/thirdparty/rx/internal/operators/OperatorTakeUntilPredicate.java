package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;

public final class OperatorTakeUntilPredicate implements Operator {
    final class ParentSubscriber extends Subscriber {
        private final Subscriber child;
        private boolean done;

        ParentSubscriber(Subscriber subscriber0) {
            this.done = false;
            this.child = subscriber0;
        }

        void downstreamRequest(long v) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            if(!this.done) {
                this.child.onError(throwable0);
            }
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }
    }

    final Func1 stopPredicate;

    public OperatorTakeUntilPredicate(Func1 func10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorTakeUntilPredicate.1 implements Producer {
            final ParentSubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OperatorTakeUntilPredicate.1(OperatorTakeUntilPredicate operatorTakeUntilPredicate0, ParentSubscriber operatorTakeUntilPredicate$ParentSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
                this.val$parent.downstreamRequest(v);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

