package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import dji.thirdparty.io.reactivex.internal.observers.DeferredScalarDisposable;

public final class MaybeToObservable extends Observable implements HasUpstreamMaybeSource {
    static final class MaybeToFlowableSubscriber extends DeferredScalarDisposable implements MaybeObserver {
        Disposable d;
        private static final long serialVersionUID;

        MaybeToFlowableSubscriber(Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.DeferredScalarDisposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource source;

    public MaybeToObservable(MaybeSource maybeSource0) {
        this.source = maybeSource0;
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        MaybeToFlowableSubscriber maybeToObservable$MaybeToFlowableSubscriber0 = new MaybeToFlowableSubscriber(observer0);
        this.source.subscribe(maybeToObservable$MaybeToFlowableSubscriber0);
    }
}

