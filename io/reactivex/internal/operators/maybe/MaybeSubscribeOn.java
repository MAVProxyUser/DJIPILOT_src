package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSubscribeOn extends AbstractMaybeWithUpstream {
    static final class SubscribeOnMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        private static final long serialVersionUID;
        final SequentialDisposable task;

        SubscribeOnMaybeObserver(MaybeObserver maybeObserver0) {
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
    }

    static final class SubscribeTask implements Runnable {
        final MaybeObserver nlh;
        final MaybeSource source;

        SubscribeTask(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;

    public MaybeSubscribeOn(MaybeSource maybeSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

