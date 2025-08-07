package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

public final class SingleDoOnSuccess extends Single {
    final class DoOnSuccess implements SingleObserver {
        final SingleObserver downstream;
        final SingleDoOnSuccess nnh;

        DoOnSuccess(SingleDoOnSuccess singleDoOnSuccess0, SingleObserver singleObserver0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            this.downstream.onSubscribe(disposable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            try {
                this.nnh.onSuccess.accept(object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onSuccess(object0);
        }
    }

    final Consumer onSuccess;
    final SingleSource source;

    public SingleDoOnSuccess(SingleSource singleSource0, Consumer consumer0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

