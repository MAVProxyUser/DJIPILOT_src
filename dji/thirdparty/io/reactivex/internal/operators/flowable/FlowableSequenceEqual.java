package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableSequenceEqual extends Flowable {
    static final class EqualCoordinator extends DeferredScalarSubscription implements EqualCoordinatorHelper {
        final BiPredicate comparer;
        final AtomicThrowable error;
        final EqualSubscriber first;
        final EqualSubscriber second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;
        final AtomicInteger wip;

        EqualCoordinator(Subscriber subscriber0, int v, BiPredicate biPredicate0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        void cancelAndClear() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void innerError(Throwable throwable0) {
            if(this.error.addThrowable(throwable0)) {
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        void subscribe(Publisher publisher0, Publisher publisher1) {
        }
    }

    interface EqualCoordinatorHelper {
        void drain();

        void innerError(Throwable arg1);
    }

    static final class EqualSubscriber extends AtomicReference implements Subscriber {
        volatile boolean done;
        final int limit;
        final EqualCoordinatorHelper parent;
        final int prefetch;
        long produced;
        volatile SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceMode;

        EqualSubscriber(EqualCoordinatorHelper flowableSequenceEqual$EqualCoordinatorHelper0, int v) {
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        void clear() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        public void request() {
        }
    }

    final BiPredicate comparer;
    final Publisher first;
    final int prefetch;
    final Publisher second;

    public FlowableSequenceEqual(Publisher publisher0, Publisher publisher1, BiPredicate biPredicate0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

