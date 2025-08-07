package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action1;

public class OperatorDoOnRequest implements Operator {
    static final class ParentSubscriber extends Subscriber {
        private final Subscriber child;

        ParentSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
            this.child.onCompleted();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        private void requestMore(long v) {
        }
    }

    final Action1 request;

    public OperatorDoOnRequest(Action1 action10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorDoOnRequest.1 implements Producer {
            final ParentSubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OperatorDoOnRequest.1(ParentSubscriber operatorDoOnRequest$ParentSubscriber0) {
                OperatorDoOnRequest.this = operatorDoOnRequest0;
                this.val$parent = operatorDoOnRequest$ParentSubscriber0;
                super();
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
                OperatorDoOnRequest.this.request.call(Long.valueOf(v));
                this.val$parent.requestMore(v);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

