package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableAll extends AbstractFlowableWithUpstream {
    static final class AllSubscriber extends DeferredScalarSubscription implements Subscriber {
        boolean done;
        final Predicate predicate;
        Subscription s;
        private static final long serialVersionUID;

        AllSubscriber(Subscriber subscriber0, Predicate predicate0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            try {
                boolean z = this.predicate.test(object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.s.cancel();
                this.onError(throwable0);
                return;
            }
            if(!z) {
                this.done = true;
                this.s.cancel();
                this.complete(Boolean.valueOf(false));
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Predicate predicate;

    public FlowableAll(Publisher publisher0, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

