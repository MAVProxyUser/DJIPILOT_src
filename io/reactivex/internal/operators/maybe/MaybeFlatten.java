package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatten extends AbstractMaybeWithUpstream {
    static final class FlatMapMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final class InnerObserver implements MaybeObserver {
            final FlatMapMaybeObserver nkX;

            InnerObserver(FlatMapMaybeObserver maybeFlatten$FlatMapMaybeObserver0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this.nkX, disposable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
                this.nkX.downstream.onSuccess(object0);
            }
        }

        final MaybeObserver downstream;
        final Function mapper;
        private static final long serialVersionUID;
        Disposable upstream;

        FlatMapMaybeObserver(MaybeObserver maybeObserver0, Function function0) {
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
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Function mapper;

    public MaybeFlatten(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

