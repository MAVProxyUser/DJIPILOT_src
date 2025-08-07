package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapBiSelector extends AbstractMaybeWithUpstream {
    static final class FlatMapBiMainObserver implements MaybeObserver, Disposable {
        static final class InnerObserver extends AtomicReference implements MaybeObserver {
            final MaybeObserver actual;
            final BiFunction resultSelector;
            private static final long serialVersionUID;
            Object value;

            InnerObserver(MaybeObserver maybeObserver0, BiFunction biFunction0) {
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
            }
        }

        final InnerObserver inner;
        final Function mapper;

        FlatMapBiMainObserver(MaybeObserver maybeObserver0, Function function0, BiFunction biFunction0) {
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
            if(DisposableHelper.setOnce(this.inner, disposable0)) {
                this.inner.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            MaybeSource maybeSource0;
            try {
                maybeSource0 = (MaybeSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.inner.actual.onError(throwable0);
                return;
            }
            if(DisposableHelper.replace(this.inner, null)) {
                this.inner.value = object0;
                maybeSource0.subscribe(this.inner);
            }
        }
    }

    final Function mapper;
    final BiFunction resultSelector;

    public MaybeFlatMapBiSelector(MaybeSource maybeSource0, Function function0, BiFunction biFunction0) {
        super(maybeSource0);
        this.mapper = function0;
        this.resultSelector = biFunction0;
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

