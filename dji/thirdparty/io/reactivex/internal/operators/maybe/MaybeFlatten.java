package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatten extends AbstractMaybeWithUpstream {
    static final class FlatMapMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final class InnerObserver implements MaybeObserver {
            InnerObserver(FlatMapMaybeObserver maybeFlatten$FlatMapMaybeObserver0) {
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

        final MaybeObserver actual;
        Disposable d;
        final Function mapper;
        private static final long serialVersionUID;

        FlatMapMaybeObserver(MaybeObserver maybeObserver0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

    final Function mapper;

    public MaybeFlatten(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

