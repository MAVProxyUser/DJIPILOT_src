package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableTakeUntilPredicate extends AbstractFlowableWithUpstream {
    static final class InnerSubscriber implements Subscriber, Subscription {
        final Subscriber actual;
        boolean done;
        final Predicate predicate;
        Subscription s;

        InnerSubscriber(Subscriber subscriber0, Predicate predicate0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            this.s.cancel();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(!this.done) {
                this.actual.onNext(object0);
                try {
                    boolean z = this.predicate.test(object0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.s.cancel();
                    this.onError(throwable0);
                    return;
                }
                if(z) {
                    this.done = true;
                    this.s.cancel();
                    this.actual.onComplete();
                    return;
                }
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            this.s.request(v);
        }
    }

    final Predicate predicate;

    public FlowableTakeUntilPredicate(Publisher publisher0, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

