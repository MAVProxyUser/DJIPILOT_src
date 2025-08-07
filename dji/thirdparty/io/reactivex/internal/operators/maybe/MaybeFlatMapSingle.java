package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapSingle extends Single {
    static final class FlatMapMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final SingleObserver actual;
        final Function mapper;
        private static final long serialVersionUID;

        FlatMapMaybeObserver(SingleObserver singleObserver0, Function function0) {
            this.actual = singleObserver0;
            this.mapper = function0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
            NoSuchElementException noSuchElementException0 = new NoSuchElementException();
            this.actual.onError(noSuchElementException0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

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

    final Function mapper;
    final MaybeSource source;

    public MaybeFlatMapSingle(MaybeSource maybeSource0, Function function0) {
        this.source = maybeSource0;
        this.mapper = function0;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        FlatMapMaybeObserver maybeFlatMapSingle$FlatMapMaybeObserver0 = new FlatMapMaybeObserver(singleObserver0, this.mapper);
        this.source.subscribe(maybeFlatMapSingle$FlatMapMaybeObserver0);
    }
}

