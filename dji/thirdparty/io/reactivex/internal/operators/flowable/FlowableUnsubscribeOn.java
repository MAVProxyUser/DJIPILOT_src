package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;

public final class FlowableUnsubscribeOn extends AbstractFlowableWithUpstream {
    static final class UnsubscribeSubscriber extends AtomicBoolean implements Subscriber, Subscription {
        final Subscriber actual;
        Subscription s;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        UnsubscribeSubscriber(Subscriber subscriber0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn.UnsubscribeSubscriber.1 implements Runnable {
                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn.UnsubscribeSubscriber.1(UnsubscribeSubscriber flowableUnsubscribeOn$UnsubscribeSubscriber0) {
                }

                @Override
                public void run() {
                    UnsubscribeSubscriber.this.s.cancel();
                }
            }

        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(!this.get()) {
                this.actual.onComplete();
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Scheduler scheduler;

    public FlowableUnsubscribeOn(Publisher publisher0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

