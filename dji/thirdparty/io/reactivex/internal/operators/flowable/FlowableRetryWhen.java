package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.processors.FlowableProcessor;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableRetryWhen extends AbstractFlowableWithUpstream {
    static final class RetryWhenSubscriber extends WhenSourceSubscriber {
        private static final long serialVersionUID;

        RetryWhenSubscriber(Subscriber subscriber0, FlowableProcessor flowableProcessor0, Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.again(throwable0);
        }
    }

    final Function handler;

    public FlowableRetryWhen(Publisher publisher0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

