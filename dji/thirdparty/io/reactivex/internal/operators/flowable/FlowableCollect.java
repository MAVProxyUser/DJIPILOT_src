package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.BiConsumer;
import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.Callable;

public final class FlowableCollect extends AbstractFlowableWithUpstream {
    static final class CollectSubscriber extends DeferredScalarSubscription implements Subscriber {
        final BiConsumer collector;
        boolean done;
        Subscription s;
        private static final long serialVersionUID;
        final Object u;

        CollectSubscriber(Subscriber subscriber0, Object object0, BiConsumer biConsumer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
            super.cancel();
            this.s.cancel();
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
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final BiConsumer collector;
    final Callable initialSupplier;

    public FlowableCollect(Publisher publisher0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

