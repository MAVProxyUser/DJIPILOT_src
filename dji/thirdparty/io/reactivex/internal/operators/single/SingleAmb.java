package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class SingleAmb extends Single {
    static final class AmbSingleObserver extends AtomicBoolean implements SingleObserver {
        final SingleObserver s;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        AmbSingleObserver(SingleObserver singleObserver0, CompositeDisposable compositeDisposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    private final SingleSource[] sources;
    private final Iterable sourcesIterable;

    public SingleAmb(SingleSource[] arr_singleSource, Iterable iterable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

