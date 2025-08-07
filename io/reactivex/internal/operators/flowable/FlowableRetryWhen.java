package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableRetryWhen extends AbstractFlowableWithUpstream {
    static final class RetryWhenSubscriber extends WhenSourceSubscriber {
        private static final long serialVersionUID;

        RetryWhenSubscriber(Subscriber subscriber0, FlowableProcessor flowableProcessor0, Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.receiver.cancel();
            this.downstream.onComplete();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.again(throwable0);
        }
    }

    final Function nkc;

    public FlowableRetryWhen(Flowable flowable0, Function function0) {
        super(flowable0);
        this.nkc = function0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        Publisher publisher0;
        SerializedSubscriber serializedSubscriber0 = new SerializedSubscriber(subscriber0);
        FlowableProcessor flowableProcessor0 = UnicastProcessor.WC(8).ekB();
        try {
            publisher0 = (Publisher)ObjectHelper.requireNonNull(this.nkc.apply(flowableProcessor0), "handler returned a null Publisher");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, subscriber0);
            return;
        }
        WhenReceiver flowableRepeatWhen$WhenReceiver0 = new WhenReceiver(this.nja);
        RetryWhenSubscriber flowableRetryWhen$RetryWhenSubscriber0 = new RetryWhenSubscriber(serializedSubscriber0, flowableProcessor0, flowableRepeatWhen$WhenReceiver0);
        flowableRepeatWhen$WhenReceiver0.subscriber = flowableRetryWhen$RetryWhenSubscriber0;
        subscriber0.onSubscribe(flowableRetryWhen$RetryWhenSubscriber0);
        publisher0.subscribe(flowableRepeatWhen$WhenReceiver0);
        flowableRepeatWhen$WhenReceiver0.onNext(Integer.valueOf(0));
    }
}

