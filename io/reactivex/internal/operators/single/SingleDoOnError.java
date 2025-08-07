package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public final class SingleDoOnError extends Single {
    final class DoOnError implements SingleObserver {
        private final SingleObserver downstream;
        final SingleDoOnError nnf;

        DoOnError(SingleDoOnError singleDoOnError0, SingleObserver singleObserver0) {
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

    final Consumer onError;
    final SingleSource source;

    public SingleDoOnError(SingleSource singleSource0, Consumer consumer0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

