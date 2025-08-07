package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleFlatMap extends Single {
    static final class SingleFlatMapCallback extends AtomicReference implements SingleObserver, Disposable {
        static final class FlatMapSingleObserver implements SingleObserver {
            final SingleObserver actual;
            final AtomicReference parent;

            FlatMapSingleObserver(AtomicReference atomicReference0, SingleObserver singleObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
                this.actual.onError(throwable0);
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

        final SingleObserver actual;
        final Function mapper;
        private static final long serialVersionUID;

        SingleFlatMapCallback(SingleObserver singleObserver0, Function function0) {
            this.actual = singleObserver0;
            this.mapper = function0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

    final Function mapper;
    final SingleSource source;

    public SingleFlatMap(SingleSource singleSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

