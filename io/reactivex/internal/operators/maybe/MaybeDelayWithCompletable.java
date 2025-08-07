package io.reactivex.internal.operators.maybe;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelayWithCompletable extends Maybe {
    static final class DelayWithMainObserver implements MaybeObserver {
        final MaybeObserver downstream;
        final AtomicReference parent;

        DelayWithMainObserver(AtomicReference atomicReference0, MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.replace(this.parent, disposable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            this.downstream.onSuccess(object0);
        }
    }

    static final class OtherObserver extends AtomicReference implements CompletableObserver, Disposable {
        final MaybeObserver downstream;
        private static final long serialVersionUID;
        final MaybeSource source;

        OtherObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final CompletableSource other;
    final MaybeSource source;

    public MaybeDelayWithCompletable(MaybeSource maybeSource0, CompletableSource completableSource0) {
        this.source = maybeSource0;
        this.other = completableSource0;
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

