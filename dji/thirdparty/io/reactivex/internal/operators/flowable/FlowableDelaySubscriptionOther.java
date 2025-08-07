package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionArbiter;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableDelaySubscriptionOther extends Flowable {
    final Publisher main;
    final Publisher other;

    public FlowableDelaySubscriptionOther(Publisher publisher0, Publisher publisher1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {

        class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther.1 implements Subscriber {
            boolean done;
            final Subscriber val$child;
            final SubscriptionArbiter val$serial;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther.1(FlowableDelaySubscriptionOther flowableDelaySubscriptionOther0, SubscriptionArbiter subscriptionArbiter0, Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onComplete() {
                if(this.done) {
                    return;
                }
                this.done = true;
                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther.1.2 flowableDelaySubscriptionOther$1$20 = new Subscriber() {
                    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
                    public void onComplete() {
                    }

                    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
                    public void onNext(Object object0) {
                        dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther.1.this.val$child.onNext(object0);
                    }

                    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                };
                FlowableDelaySubscriptionOther.this.main.subscribe(flowableDelaySubscriptionOther$1$20);
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onSubscribe(Subscription subscription0) {

                class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther.1.1 implements Subscription {
                    final Subscription val$s;

                    dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther.1.1(dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther.1 flowableDelaySubscriptionOther$10, Subscription subscription0) {
                    }

                    @Override  // dji.thirdparty.org.reactivestreams.Subscription
                    public void cancel() {
                    }

                    @Override  // dji.thirdparty.org.reactivestreams.Subscription
                    public void request(long v) {
                    }
                }

            }
        }

    }
}

