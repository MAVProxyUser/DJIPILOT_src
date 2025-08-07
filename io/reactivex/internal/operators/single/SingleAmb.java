package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class SingleAmb extends Single {
    static final class AmbSingleObserver extends AtomicBoolean implements SingleObserver {
        final SingleObserver downstream;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        AmbSingleObserver(SingleObserver singleObserver0, CompositeDisposable compositeDisposable0) {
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

    private final SingleSource[] nmX;
    private final Iterable sourcesIterable;

    public SingleAmb(SingleSource[] arr_singleSource, Iterable iterable0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

