package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTimeoutMaybe extends AbstractMaybeWithUpstream {
    static final class TimeoutFallbackMaybeObserver extends AtomicReference implements MaybeObserver {
        final MaybeObserver actual;
        private static final long serialVersionUID;

        TimeoutFallbackMaybeObserver(MaybeObserver maybeObserver0) {
            this.actual = maybeObserver0;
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

    static final class TimeoutMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver actual;
        final MaybeSource fallback;
        final TimeoutOtherMaybeObserver other;
        final TimeoutFallbackMaybeObserver otherObserver;
        private static final long serialVersionUID;

        TimeoutMainMaybeObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this, disposable0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        public void otherComplete() {
            if(DisposableHelper.dispose(this)) {
                MaybeSource maybeSource0 = this.fallback;
                if(maybeSource0 == null) {
                    TimeoutException timeoutException0 = new TimeoutException();
                    this.actual.onError(timeoutException0);
                    return;
                }
                maybeSource0.subscribe(this.otherObserver);
            }
        }

        public void otherError(Throwable throwable0) {
        }
    }

    static final class TimeoutOtherMaybeObserver extends AtomicReference implements MaybeObserver {
        final TimeoutMainMaybeObserver parent;
        private static final long serialVersionUID;

        TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver maybeTimeoutMaybe$TimeoutMainMaybeObserver0) {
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
            this.parent.otherComplete();
        }
    }

    final MaybeSource fallback;
    final MaybeSource other;

    public MaybeTimeoutMaybe(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

