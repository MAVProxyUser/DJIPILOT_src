package io.reactivex.internal.operators.completable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.Callable;

public final class CompletableToSingle extends Single {
    final class ToSingle implements CompletableObserver {
        private final SingleObserver niX;
        final CompletableToSingle niY;

        ToSingle(CompletableToSingle completableToSingle0, SingleObserver singleObserver0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Object completionValue;
    final Callable completionValueSupplier;
    final CompletableSource source;

    public CompletableToSingle(CompletableSource completableSource0, Callable callable0, Object object0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

