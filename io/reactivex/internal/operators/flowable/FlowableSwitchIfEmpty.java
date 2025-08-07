package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSwitchIfEmpty extends AbstractFlowableWithUpstream {
    static final class SwitchIfEmptySubscriber implements FlowableSubscriber {
        final Subscriber downstream;
        boolean empty;
        final SubscriptionArbiter nkn;
        final Publisher other;

        SwitchIfEmptySubscriber(Subscriber subscriber0, Publisher publisher0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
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
    }

    final Publisher other;

    public FlowableSwitchIfEmpty(Flowable flowable0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        SwitchIfEmptySubscriber flowableSwitchIfEmpty$SwitchIfEmptySubscriber0 = new SwitchIfEmptySubscriber(subscriber0, this.other);
        subscriber0.onSubscribe(flowableSwitchIfEmpty$SwitchIfEmptySubscriber0.nkn);
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableSwitchIfEmpty$SwitchIfEmptySubscriber0);
    }
}

