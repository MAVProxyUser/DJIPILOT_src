package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapSingle extends Single {
    static final class FlatMapMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final SingleObserver downstream;
        final Function mapper;
        private static final long serialVersionUID;

        FlatMapMaybeObserver(SingleObserver singleObserver0, Function function0) {
            this.downstream = singleObserver0;
            this.mapper = function0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            NoSuchElementException noSuchElementException0 = new NoSuchElementException();
            this.downstream.onError(noSuchElementException0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    static final class FlatMapSingleObserver implements SingleObserver {
        final SingleObserver downstream;
        final AtomicReference parent;

        FlatMapSingleObserver(AtomicReference atomicReference0, SingleObserver singleObserver0) {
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

    public MaybeFlatMapSingle(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

