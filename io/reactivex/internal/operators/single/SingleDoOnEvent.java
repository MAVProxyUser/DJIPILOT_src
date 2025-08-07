package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;

public final class SingleDoOnEvent extends Single {
    final class DoOnEvent implements SingleObserver {
        private final SingleObserver downstream;
        final SingleDoOnEvent nng;

        DoOnEvent(SingleDoOnEvent singleDoOnEvent0, SingleObserver singleObserver0) {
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
                this.nng.nkR.accept(object0, null);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onSuccess(object0);
        }
    }

    final BiConsumer nkR;
    final SingleSource source;

    public SingleDoOnEvent(SingleSource singleSource0, BiConsumer biConsumer0) {
        this.source = singleSource0;
        this.nkR = biConsumer0;
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        DoOnEvent singleDoOnEvent$DoOnEvent0 = new DoOnEvent(this, singleObserver0);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleDoOnEvent$DoOnEvent0);
    }
}

