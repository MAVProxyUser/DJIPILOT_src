package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSubscribeOn extends AbstractMaybeWithUpstream {
    static final class SubscribeOnMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver actual;
        private static final long serialVersionUID;
        final SequentialDisposable task;

        SubscribeOnMaybeObserver(MaybeObserver maybeObserver0) {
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
        }
    }

    static final class SubscribeTask implements Runnable {
        final MaybeObserver observer;
        final MaybeSource source;

        SubscribeTask(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;

    public MaybeSubscribeOn(MaybeSource maybeSource0, Scheduler scheduler0) {
        super(maybeSource0);
        this.scheduler = scheduler0;
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

