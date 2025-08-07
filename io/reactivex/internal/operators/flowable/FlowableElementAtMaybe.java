package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

public final class FlowableElementAtMaybe extends Maybe implements FuseToFlowable {
    static final class ElementAtSubscriber implements FlowableSubscriber, Disposable {
        long count;
        boolean done;
        final MaybeObserver downstream;
        final long index;
        Subscription upstream;

        ElementAtSubscriber(MaybeObserver maybeObserver0, long v) {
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

    final long index;
    final Flowable nja;

    public FlowableElementAtMaybe(Flowable flowable0, long v) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        ElementAtSubscriber flowableElementAtMaybe$ElementAtSubscriber0 = new ElementAtSubscriber(maybeObserver0, this.index);
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableElementAtMaybe$ElementAtSubscriber0);
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new FlowableElementAt(this.nja, this.index, null, false));
    }
}

