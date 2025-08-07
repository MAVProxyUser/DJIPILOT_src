package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;

public final class FlowableAnySingle extends Single implements FuseToFlowable {
    static final class AnySubscriber implements FlowableSubscriber, Disposable {
        boolean done;
        final SingleObserver downstream;
        final Predicate predicate;
        Subscription upstream;

        AnySubscriber(SingleObserver singleObserver0, Predicate predicate0) {
            this.downstream = singleObserver0;
            this.predicate = predicate0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
                boolean z = this.predicate.test(object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.upstream.cancel();
                this.upstream = SubscriptionHelper.CANCELLED;
                this.onError(throwable0);
                return;
            }
            if(z) {
                this.done = true;
                this.upstream.cancel();
                this.upstream = SubscriptionHelper.CANCELLED;
                this.downstream.onSuccess(Boolean.valueOf(true));
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Flowable nja;
    final Predicate predicate;

    public FlowableAnySingle(Flowable flowable0, Predicate predicate0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
    }
}

