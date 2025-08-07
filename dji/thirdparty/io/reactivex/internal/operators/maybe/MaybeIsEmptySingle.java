package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToMaybe;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;

public final class MaybeIsEmptySingle extends Single implements FuseToMaybe, HasUpstreamMaybeSource {
    static final class IsEmptyMaybeObserver implements MaybeObserver, Disposable {
        final SingleObserver actual;
        Disposable d;

        IsEmptyMaybeObserver(SingleObserver singleObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.d.dispose();
            this.d = DisposableHelper.DISPOSED;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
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

    public MaybeIsEmptySingle(MaybeSource maybeSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToMaybe
    public Maybe fuseToMaybe() {
        return RxJavaPlugins.onAssembly(new MaybeIsEmpty(this.source));
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource source() {
        return this.source;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        IsEmptyMaybeObserver maybeIsEmptySingle$IsEmptyMaybeObserver0 = new IsEmptyMaybeObserver(singleObserver0);
        this.source.subscribe(maybeIsEmptySingle$IsEmptyMaybeObserver0);
    }
}

