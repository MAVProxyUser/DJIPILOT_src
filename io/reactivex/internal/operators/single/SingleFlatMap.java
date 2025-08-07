package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleFlatMap extends Single {
    static final class SingleFlatMapCallback extends AtomicReference implements SingleObserver, Disposable {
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
                this.downstream.onSuccess(object0);
            }
        }

        final SingleObserver downstream;
        final Function mapper;
        private static final long serialVersionUID;

        SingleFlatMapCallback(SingleObserver singleObserver0, Function function0) {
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

    final Function mapper;
    final SingleSource source;

    public SingleFlatMap(SingleSource singleSource0, Function function0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        SingleFlatMapCallback singleFlatMap$SingleFlatMapCallback0 = new SingleFlatMapCallback(singleObserver0, this.mapper);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleFlatMap$SingleFlatMapCallback0);
    }
}

