package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

public final class FlowableCollectSingle extends Single implements FuseToFlowable {
    static final class CollectSubscriber implements FlowableSubscriber, Disposable {
        final BiConsumer collector;
        boolean done;
        final SingleObserver downstream;
        final Object u;
        Subscription upstream;

        CollectSubscriber(SingleObserver singleObserver0, Object object0, BiConsumer biConsumer0) {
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
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.upstream = SubscriptionHelper.CANCELLED;
            this.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }
    }

    final BiConsumer collector;
    final Callable initialSupplier;
    final Flowable nja;

    public FlowableCollectSingle(Flowable flowable0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new FlowableCollect(this.nja, this.initialSupplier, this.collector));
    }
}

