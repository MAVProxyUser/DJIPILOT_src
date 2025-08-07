package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.HasUpstreamSingleSource;

public final class MaybeFromSingle extends Maybe implements HasUpstreamSingleSource {
    static final class FromSingleObserver implements SingleObserver, Disposable {
        final MaybeObserver downstream;
        Disposable upstream;

        FromSingleObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final SingleSource source;

    public MaybeFromSingle(SingleSource singleSource0) {
        this.source = singleSource0;
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamSingleSource
    public SingleSource eiO() {
    }
}

