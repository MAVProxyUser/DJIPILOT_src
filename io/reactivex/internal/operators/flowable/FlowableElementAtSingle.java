package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

public final class FlowableElementAtSingle extends Single implements FuseToFlowable {
    static final class ElementAtSubscriber implements FlowableSubscriber, Disposable {
        long count;
        final Object defaultValue;
        boolean done;
        final SingleObserver downstream;
        final long index;
        Subscription upstream;

        ElementAtSubscriber(SingleObserver singleObserver0, long v, Object object0) {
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
        }
    }

    final Object defaultValue;
    final long index;
    final Flowable nja;

    public FlowableElementAtSingle(Flowable flowable0, long v, Object object0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        ElementAtSubscriber flowableElementAtSingle$ElementAtSubscriber0 = new ElementAtSubscriber(singleObserver0, this.index, this.defaultValue);
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableElementAtSingle$ElementAtSubscriber0);
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new FlowableElementAt(this.nja, this.index, this.defaultValue, true));
    }
}

