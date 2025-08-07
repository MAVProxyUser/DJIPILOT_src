package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapSingleElement extends Maybe {
    static final class FlatMapMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final Function mapper;
        private static final long serialVersionUID;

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
            if(DisposableHelper.setOnce(this, disposable0)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    static final class FlatMapSingleObserver implements SingleObserver {
        final MaybeObserver downstream;
        final AtomicReference parent;

        FlatMapSingleObserver(AtomicReference atomicReference0, MaybeObserver maybeObserver0) {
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

    final Function mapper;
    final MaybeSource source;

    public MaybeFlatMapSingleElement(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

