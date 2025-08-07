package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;

public final class OperatorSkip implements Operator {
    final int toSkip;

    public OperatorSkip(int v) {
    }

    public Subscriber call(Subscriber subscriber0) {
        return new Subscriber(subscriber0, subscriber0) {
            int skipped;
            final Subscriber val$child;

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
                this.val$child.setProducer(producer0);
                producer0.request(((long)OperatorSkip.this.toSkip));
            }
        };
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

