package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeUnsubscribeOn extends AbstractMaybeWithUpstream {
    static final class UnsubscribeOnMaybeObserver extends AtomicReference implements MaybeObserver, Disposable, Runnable {
        final MaybeObserver downstream;
        Disposable ds;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        UnsubscribeOnMaybeObserver(MaybeObserver maybeObserver0, Scheduler scheduler0) {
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
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            this.downstream.onSuccess(object0);
        }

        @Override
        public void run() {
            this.ds.dispose();
        }
    }

    final Scheduler scheduler;

    public MaybeUnsubscribeOn(MaybeSource maybeSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

