package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;

public final class MaybeMap extends AbstractMaybeWithUpstream {
    static final class MapMaybeObserver implements MaybeObserver, Disposable {
        final MaybeObserver actual;
        Disposable d;
        final Function mapper;

        MapMaybeObserver(MaybeObserver maybeObserver0, Function function0) {
            this.actual = maybeObserver0;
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
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            Object object1;
            try {
                object1 = ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null item");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.actual.onError(throwable0);
                return;
            }
            this.actual.onSuccess(object1);
        }
    }

    final Function mapper;

    public MaybeMap(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

