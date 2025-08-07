package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableSwitchIfEmpty extends AbstractFlowableWithUpstream {
    static final class SwitchIfEmptySubscriber implements Subscriber {
        final Subscriber actual;
        final SubscriptionArbiter arbiter;
        boolean empty;
        final Publisher other;

        SwitchIfEmptySubscriber(Subscriber subscriber0, Publisher publisher0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.empty) {
                this.empty = false;
            }
            this.actual.onNext(object0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Publisher other;

    public FlowableSwitchIfEmpty(Publisher publisher0, Publisher publisher1) {
        super(publisher0);
        this.other = publisher1;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

