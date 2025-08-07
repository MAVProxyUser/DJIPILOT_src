package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.reactivestreams.Subscriber;

public final class MaybeToFlowable extends Flowable implements HasUpstreamMaybeSource {
    static final class MaybeToFlowableSubscriber extends DeferredScalarSubscription implements MaybeObserver {
        private static final long serialVersionUID;
        Disposable upstream;

        MaybeToFlowableSubscriber(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource source;

    public MaybeToFlowable(MaybeSource maybeSource0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        MaybeToFlowableSubscriber maybeToFlowable$MaybeToFlowableSubscriber0 = new MaybeToFlowableSubscriber(subscriber0);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeToFlowable$MaybeToFlowableSubscriber0);
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource eiL() {
    }
}

