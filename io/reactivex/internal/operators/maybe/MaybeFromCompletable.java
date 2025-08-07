package io.reactivex.internal.operators.maybe;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamCompletableSource;

public final class MaybeFromCompletable extends Maybe implements HasUpstreamCompletableSource {
    static final class FromCompletableObserver implements CompletableObserver, Disposable {
        final MaybeObserver downstream;
        Disposable upstream;

        FromCompletableObserver(MaybeObserver maybeObserver0) {
            this.downstream = maybeObserver0;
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
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final CompletableSource source;

    public MaybeFromCompletable(CompletableSource completableSource0) {
        this.source = completableSource0;
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        FromCompletableObserver maybeFromCompletable$FromCompletableObserver0 = new FromCompletableObserver(maybeObserver0);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeFromCompletable$FromCompletableObserver0);
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamCompletableSource
    public CompletableSource eiK() {
        return this.source;
    }
}

