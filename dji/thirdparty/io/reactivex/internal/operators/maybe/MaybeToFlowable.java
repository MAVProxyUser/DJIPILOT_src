package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class MaybeToFlowable extends Flowable implements HasUpstreamMaybeSource {
    static final class MaybeToFlowableSubscriber extends DeferredScalarSubscription implements MaybeObserver {
        Disposable d;
        private static final long serialVersionUID;

        MaybeToFlowableSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.d, disposable0)) {
                this.d = disposable0;
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource source;

    public MaybeToFlowable(MaybeSource maybeSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        MaybeToFlowableSubscriber maybeToFlowable$MaybeToFlowableSubscriber0 = new MaybeToFlowableSubscriber(subscriber0);
        this.source.subscribe(maybeToFlowable$MaybeToFlowableSubscriber0);
    }
}

