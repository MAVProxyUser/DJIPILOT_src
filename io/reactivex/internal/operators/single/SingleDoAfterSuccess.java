package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public final class SingleDoAfterSuccess extends Single {
    static final class DoAfterObserver implements SingleObserver, Disposable {
        final SingleObserver downstream;
        final Consumer nkQ;
        Disposable upstream;

        DoAfterObserver(SingleObserver singleObserver0, Consumer consumer0) {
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

    final Consumer nkQ;
    final SingleSource source;

    public SingleDoAfterSuccess(SingleSource singleSource0, Consumer consumer0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        DoAfterObserver singleDoAfterSuccess$DoAfterObserver0 = new DoAfterObserver(singleObserver0, this.nkQ);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleDoAfterSuccess$DoAfterObserver0);
    }
}

