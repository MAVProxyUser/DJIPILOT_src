package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.CompositeException;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeOnErrorNext extends AbstractMaybeWithUpstream {
    static final class OnErrorNextMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class NextMaybeObserver implements MaybeObserver {
            final MaybeObserver actual;
            final AtomicReference d;

            NextMaybeObserver(MaybeObserver maybeObserver0, AtomicReference atomicReference0) {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
                this.actual.onError(throwable0);
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
                this.actual.onSuccess(object0);
            }
        }

        final MaybeObserver actual;
        final boolean allowFatal;
        final Function resumeFunction;
        private static final long serialVersionUID;

        OnErrorNextMaybeObserver(MaybeObserver maybeObserver0, Function function0, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            MaybeSource maybeSource0;
            if(!this.allowFatal && !(throwable0 instanceof Exception)) {
                this.actual.onError(throwable0);
                return;
            }
            try {
                maybeSource0 = (MaybeSource)ObjectHelper.requireNonNull(this.resumeFunction.apply(throwable0), "The resumeFunction returned a null MaybeSource");
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                this.actual.onError(compositeException0);
                return;
            }
            DisposableHelper.replace(this, null);
            maybeSource0.subscribe(new NextMaybeObserver(this.actual, this));
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.setOnce(this, disposable0)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final boolean allowFatal;
    final Function resumeFunction;

    public MaybeOnErrorNext(MaybeSource maybeSource0, Function function0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

