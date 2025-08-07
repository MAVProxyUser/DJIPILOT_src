package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeZipArray extends Maybe {
    final class SingletonArrayFunc implements Function {
        final MaybeZipArray nlk;

        SingletonArrayFunc(MaybeZipArray maybeZipArray0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class ZipCoordinator extends AtomicInteger implements Disposable {
        final MaybeObserver downstream;
        final ZipMaybeObserver[] observers;
        private static final long serialVersionUID;
        final Object[] values;
        final Function zipper;

        ZipCoordinator(MaybeObserver maybeObserver0, int v, Function function0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeExcept(int v) {
        }

        void innerComplete(int v) {
            if(this.getAndSet(0) > 0) {
                this.disposeExcept(v);
                this.downstream.onComplete();
            }
        }

        void innerError(Throwable throwable0, int v) {
            if(this.getAndSet(0) > 0) {
                this.disposeExcept(v);
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        void innerSuccess(Object object0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() <= 0;
        }
    }

    static final class ZipMaybeObserver extends AtomicReference implements MaybeObserver {
        final int index;
        final ZipCoordinator parent;
        private static final long serialVersionUID;

        ZipMaybeObserver(ZipCoordinator maybeZipArray$ZipCoordinator0, int v) {
        }

        public void dispose() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource[] sources;
    final Function zipper;

    public MaybeZipArray(MaybeSource[] arr_maybeSource, Function function0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

