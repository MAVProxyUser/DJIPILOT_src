package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;

public final class MaybePeek extends AbstractMaybeWithUpstream {
    static final class MaybePeekObserver implements MaybeObserver, Disposable {
        final MaybeObserver actual;
        Disposable d;
        final MaybePeek parent;

        MaybePeekObserver(MaybeObserver maybeObserver0, MaybePeek maybePeek0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void onAfterTerminate() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
            if(this.d == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                this.parent.onCompleteCall.run();
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.onErrorInner(throwable0);
                return;
            }
            this.d = DisposableHelper.DISPOSED;
            this.actual.onComplete();
            this.onAfterTerminate();
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        void onErrorInner(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Action onAfterTerminate;
    final Action onCompleteCall;
    final Action onDisposeCall;
    final Consumer onErrorCall;
    final Consumer onSubscribeCall;
    final Consumer onSuccessCall;

    public MaybePeek(MaybeSource maybeSource0, Consumer consumer0, Consumer consumer1, Consumer consumer2, Action action0, Action action1, Action action2) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

