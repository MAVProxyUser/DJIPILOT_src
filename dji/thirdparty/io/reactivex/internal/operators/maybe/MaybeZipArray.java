package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeZipArray extends Maybe {
    static final class ZipCoordinator extends AtomicInteger implements Disposable {
        final MaybeObserver actual;
        final ZipMaybeObserver[] observers;
        private static final long serialVersionUID;
        final Object[] values;
        final Function zipper;

        ZipCoordinator(MaybeObserver maybeObserver0, int v, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(this.getAndSet(0) > 0) {
                ZipMaybeObserver[] arr_maybeZipArray$ZipMaybeObserver = this.observers;
                for(int v = 0; v < arr_maybeZipArray$ZipMaybeObserver.length; ++v) {
                    arr_maybeZipArray$ZipMaybeObserver[v].dispose();
                }
            }
        }

        void disposeExcept(int v) {
        }

        void innerComplete(int v) {
        }

        void innerError(Throwable throwable0, int v) {
        }

        void innerSuccess(Object object0, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class ZipMaybeObserver extends AtomicReference implements MaybeObserver {
        final int index;
        final ZipCoordinator parent;
        private static final long serialVersionUID;

        ZipMaybeObserver(ZipCoordinator maybeZipArray$ZipCoordinator0, int v) {
        }

        public void dispose() {
            DisposableHelper.dispose(this);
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

    final MaybeSource[] sources;
    final Function zipper;

    public MaybeZipArray(MaybeSource[] arr_maybeSource, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeZipArray.1 implements Function {
            dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeZipArray.1(MaybeZipArray maybeZipArray0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return MaybeZipArray.this.zipper.apply(new Object[]{object0});
            }
        }

    }
}

