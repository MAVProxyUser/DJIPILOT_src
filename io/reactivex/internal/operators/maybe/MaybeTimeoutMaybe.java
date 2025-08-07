package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTimeoutMaybe extends AbstractMaybeWithUpstream {
    static final class TimeoutFallbackMaybeObserver extends AtomicReference implements MaybeObserver {
        final MaybeObserver downstream;
        private static final long serialVersionUID;

        TimeoutFallbackMaybeObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    static final class TimeoutMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final MaybeSource fallback;
        final TimeoutOtherMaybeObserver other;
        final TimeoutFallbackMaybeObserver otherObserver;
        private static final long serialVersionUID;

        TimeoutMainMaybeObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            DisposableHelper.dispose(this.other);
            if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        public void otherComplete() {
            if(DisposableHelper.dispose(this)) {
                MaybeSource maybeSource0 = this.fallback;
                if(maybeSource0 == null) {
                    TimeoutException timeoutException0 = new TimeoutException();
                    this.downstream.onError(timeoutException0);
                    return;
                }
                maybeSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.otherObserver);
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
            this.parent.otherComplete();
        }
    }

    final MaybeSource fallback;
    final MaybeSource other;

    public MaybeTimeoutMaybe(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

