package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableAnySingle extends Single implements FuseToFlowable {
    static final class AnySubscriber implements Disposable, Subscriber {
        final SingleObserver actual;
        boolean done;
        final Predicate predicate;
        Subscription s;

        AnySubscriber(SingleObserver singleObserver0, Predicate predicate0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.s = SubscriptionHelper.CANCELLED;
            this.actual.onError(throwable0);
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
                this.s = SubscriptionHelper.CANCELLED;
                this.onError(throwable0);
                return;
            }
            if(z) {
                this.done = true;
                this.s.cancel();
                this.s = SubscriptionHelper.CANCELLED;
                this.actual.onSuccess(Boolean.valueOf(true));
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Predicate predicate;
    final Publisher source;

    public FlowableAnySingle(Publisher publisher0, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable fuseToFlowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        AnySubscriber flowableAnySingle$AnySubscriber0 = new AnySubscriber(singleObserver0, this.predicate);
        this.source.subscribe(flowableAnySingle$AnySubscriber0);
    }
}

