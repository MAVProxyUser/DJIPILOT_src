package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTakeUntilMaybe extends AbstractMaybeWithUpstream {
    static final class TakeUntilMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class TakeUntilOtherMaybeObserver extends AtomicReference implements MaybeObserver {
            final TakeUntilMainMaybeObserver parent;
            private static final long serialVersionUID;

            TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
                this.parent.otherError(throwable0);
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        final MaybeObserver actual;
        final TakeUntilOtherMaybeObserver other;
        private static final long serialVersionUID;

        TakeUntilMainMaybeObserver(MaybeObserver maybeObserver0) {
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
            DisposableHelper.dispose(this.other);
            if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.actual.onComplete();
            }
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

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
            if(DisposableHelper.dispose(this)) {
                this.actual.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }
    }

    final MaybeSource other;

    public MaybeTakeUntilMaybe(MaybeSource maybeSource0, MaybeSource maybeSource1) {
        super(maybeSource0);
        this.other = maybeSource1;
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

