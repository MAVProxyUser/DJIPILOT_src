package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapNotification extends AbstractMaybeWithUpstream {
    static final class FlatMapMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final class InnerObserver implements MaybeObserver {
            InnerObserver(FlatMapMaybeObserver maybeFlatMapNotification$FlatMapMaybeObserver0) {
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
        final Callable onCompleteSupplier;
        final Function onErrorMapper;
        final Function onSuccessMapper;
        private static final long serialVersionUID;

        FlatMapMaybeObserver(MaybeObserver maybeObserver0, Function function0, Function function1, Callable callable0) {
            this.actual = maybeObserver0;
            this.onSuccessMapper = function0;
            this.onErrorMapper = function1;
            this.onCompleteSupplier = callable0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            this.d.dispose();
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
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Callable onCompleteSupplier;
    final Function onErrorMapper;
    final Function onSuccessMapper;

    public MaybeFlatMapNotification(MaybeSource maybeSource0, Function function0, Function function1, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

