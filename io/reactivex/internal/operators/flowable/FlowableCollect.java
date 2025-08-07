package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableCollect extends AbstractFlowableWithUpstream {
    static final class CollectSubscriber extends DeferredScalarSubscription implements FlowableSubscriber {
        final BiConsumer collector;
        boolean done;
        private static final long serialVersionUID;
        final Object u;
        Subscription upstream;

        CollectSubscriber(Subscriber subscriber0, Object object0, BiConsumer biConsumer0) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            try {
                this.collector.accept(this.u, object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.upstream.cancel();
                this.onError(throwable0);
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final BiConsumer collector;
    final Callable initialSupplier;

    public FlowableCollect(Flowable flowable0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

