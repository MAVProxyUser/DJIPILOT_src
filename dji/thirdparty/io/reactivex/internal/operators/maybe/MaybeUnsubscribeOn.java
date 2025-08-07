package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeUnsubscribeOn extends AbstractMaybeWithUpstream {
    static final class UnsubscribeOnMaybeObserver extends AtomicReference implements MaybeObserver, Disposable, Runnable {
        final MaybeObserver actual;
        Disposable ds;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        UnsubscribeOnMaybeObserver(MaybeObserver maybeObserver0, Scheduler scheduler0) {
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
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            this.actual.onSuccess(object0);
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;

    public MaybeUnsubscribeOn(MaybeSource maybeSource0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

