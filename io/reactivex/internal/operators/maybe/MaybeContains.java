package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

public final class MaybeContains extends Single implements HasUpstreamMaybeSource {
    static final class ContainsMaybeObserver implements MaybeObserver, Disposable {
        final SingleObserver downstream;
        Disposable upstream;
        final Object value;

        ContainsMaybeObserver(SingleObserver singleObserver0, Object object0) {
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
        }
    }

    final MaybeSource source;
    final Object value;

    public MaybeContains(MaybeSource maybeSource0, Object object0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        ContainsMaybeObserver maybeContains$ContainsMaybeObserver0 = new ContainsMaybeObserver(singleObserver0, this.value);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeContains$ContainsMaybeObserver0);
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource eiL() {
        return this.source;
    }
}

