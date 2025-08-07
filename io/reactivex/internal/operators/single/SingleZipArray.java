package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleZipArray extends Single {
    final class SingletonArrayFunc implements Function {
        final SingleZipArray nnw;

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class ZipCoordinator extends AtomicInteger implements Disposable {
        final SingleObserver downstream;
        final ZipSingleObserver[] observers;
        private static final long serialVersionUID;
        final Object[] values;
        final Function zipper;

        ZipCoordinator(SingleObserver singleObserver0, int v, Function function0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeExcept(int v) {
            ZipSingleObserver[] arr_singleZipArray$ZipSingleObserver = this.observers;
            for(int v1 = 0; v1 < v; ++v1) {
                arr_singleZipArray$ZipSingleObserver[v1].dispose();
            }
            while(true) {
                ++v;
                if(v >= arr_singleZipArray$ZipSingleObserver.length) {
                    return;
                }
                arr_singleZipArray$ZipSingleObserver[v].dispose();
            }
        }

        void innerError(Throwable throwable0, int v) {
        }

        void innerSuccess(Object object0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() <= 0;
        }
    }

    static final class ZipSingleObserver extends AtomicReference implements SingleObserver {
        final int index;
        final ZipCoordinator parent;
        private static final long serialVersionUID;

        ZipSingleObserver(ZipCoordinator singleZipArray$ZipCoordinator0, int v) {
        }

        public void dispose() {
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

    final SingleSource[] nmX;
    final Function zipper;

    public SingleZipArray(SingleSource[] arr_singleSource, Function function0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

