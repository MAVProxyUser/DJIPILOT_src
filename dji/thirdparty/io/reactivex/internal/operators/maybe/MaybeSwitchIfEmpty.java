package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSwitchIfEmpty extends AbstractMaybeWithUpstream {
    static final class SwitchIfEmptyMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class OtherMaybeObserver implements MaybeObserver {
            final MaybeObserver actual;
            final AtomicReference parent;

            OtherMaybeObserver(MaybeObserver maybeObserver0, AtomicReference atomicReference0) {
                this.actual = maybeObserver0;
                this.parent = atomicReference0;
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onComplete() {
                this.actual.onComplete();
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

        final MaybeObserver actual;
        final MaybeSource other;
        private static final long serialVersionUID;

        SwitchIfEmptyMaybeObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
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
            this.actual.onSuccess(object0);
        }
    }

    final MaybeSource other;

    public MaybeSwitchIfEmpty(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

