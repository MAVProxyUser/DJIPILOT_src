package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableDoOnLifecycle extends AbstractFlowableWithUpstream {
    static final class SubscriptionLambdaSubscriber implements FlowableSubscriber, Subscription {
        final Subscriber downstream;
        final LongConsumer njC;
        final Action njD;
        final Consumer onSubscribe;
        Subscription upstream;

        SubscriptionLambdaSubscriber(Subscriber subscriber0, Consumer consumer0, LongConsumer longConsumer0, Action action0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            Subscription subscription0 = this.upstream;
            if(subscription0 != SubscriptionHelper.CANCELLED) {
                this.upstream = SubscriptionHelper.CANCELLED;
                try {
                    this.njD.run();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    RxJavaPlugins.onError(throwable0);
                    subscription0.cancel();
                    return;
                }
                subscription0.cancel();
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.upstream != SubscriptionHelper.CANCELLED) {
                this.downstream.onComplete();
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    private final LongConsumer njC;
    private final Action njD;
    private final Consumer onSubscribe;

    public FlowableDoOnLifecycle(Flowable flowable0, Consumer consumer0, LongConsumer longConsumer0, Action action0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

