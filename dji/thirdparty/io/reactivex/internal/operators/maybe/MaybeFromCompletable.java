package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamCompletableSource;

public final class MaybeFromCompletable extends Maybe implements HasUpstreamCompletableSource {
    static final class FromCompletableObserver implements CompletableObserver, Disposable {
        final MaybeObserver actual;
        Disposable d;

        FromCompletableObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.d.dispose();
            this.d = DisposableHelper.DISPOSED;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final CompletableSource source;

    public MaybeFromCompletable(CompletableSource completableSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamCompletableSource
    public CompletableSource source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

