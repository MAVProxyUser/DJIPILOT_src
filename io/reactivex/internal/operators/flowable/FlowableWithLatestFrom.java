package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWithLatestFrom extends AbstractFlowableWithUpstream {
    final class FlowableWithLatestSubscriber implements FlowableSubscriber {
        private final WithLatestFromSubscriber nkF;
        final FlowableWithLatestFrom nkG;

        FlowableWithLatestSubscriber(FlowableWithLatestFrom flowableWithLatestFrom0, WithLatestFromSubscriber flowableWithLatestFrom$WithLatestFromSubscriber0) {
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

    static final class WithLatestFromSubscriber extends AtomicReference implements ConditionalSubscriber, Subscription {
        final BiFunction combiner;
        final Subscriber downstream;
        final AtomicReference other;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        WithLatestFromSubscriber(Subscriber subscriber0, BiFunction biFunction0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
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
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, subscription0);
        }

        public void otherError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
            Object object2;
            Object object1 = this.get();
            if(object1 != null) {
                try {
                    object2 = ObjectHelper.requireNonNull(this.combiner.apply(object0, object1), "The combiner returned a null value");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.cancel();
                    this.downstream.onError(throwable0);
                    return false;
                }
                this.downstream.onNext(object2);
                return true;
            }
            return false;
        }
    }

    final BiFunction combiner;
    final Publisher other;

    public FlowableWithLatestFrom(Flowable flowable0, BiFunction biFunction0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

