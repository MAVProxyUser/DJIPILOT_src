package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableConcatArray extends Completable {
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {
        final CompletableObserver actual;
        int index;
        final SequentialDisposable sd;
        private static final long serialVersionUID;
        final CompletableSource[] sources;

        ConcatInnerObserver(CompletableObserver completableObserver0, CompletableSource[] arr_completableSource) {
        }

        void next() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
            this.sd.update(disposable0);
        }
    }

    final CompletableSource[] sources;

    public CompletableConcatArray(CompletableSource[] arr_completableSource) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
        ConcatInnerObserver completableConcatArray$ConcatInnerObserver0 = new ConcatInnerObserver(completableObserver0, this.sources);
        completableObserver0.onSubscribe(completableConcatArray$ConcatInnerObserver0.sd);
        completableConcatArray$ConcatInnerObserver0.next();
    }
}

