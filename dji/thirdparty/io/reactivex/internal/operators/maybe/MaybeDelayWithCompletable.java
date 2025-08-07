package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelayWithCompletable extends Maybe {
    static final class DelayWithMainObserver implements MaybeObserver {
        final MaybeObserver actual;
        final AtomicReference parent;

        DelayWithMainObserver(AtomicReference atomicReference0, MaybeObserver maybeObserver0) {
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
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    static final class OtherObserver extends AtomicReference implements CompletableObserver, Disposable {
        final MaybeObserver actual;
        private static final long serialVersionUID;
        final MaybeSource source;

        OtherObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final CompletableSource other;
    final MaybeSource source;

    public MaybeDelayWithCompletable(MaybeSource maybeSource0, CompletableSource completableSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        OtherObserver maybeDelayWithCompletable$OtherObserver0 = new OtherObserver(maybeObserver0, this.source);
        this.other.subscribe(maybeDelayWithCompletable$OtherObserver0);
    }
}

