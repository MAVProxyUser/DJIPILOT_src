package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;

public final class CompletableFromSingle extends Completable {
    static final class CompletableFromSingleObserver implements SingleObserver {
        final CompletableObserver niM;

        CompletableFromSingleObserver(CompletableObserver completableObserver0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.niM.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final SingleSource niO;

    public CompletableFromSingle(SingleSource singleSource0) {
        this.niO = singleSource0;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

