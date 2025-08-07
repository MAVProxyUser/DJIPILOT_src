package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableMergeIterable extends Completable {
    static final class MergeCompletableObserver extends AtomicBoolean implements CompletableObserver {
        final CompletableObserver actual;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        final AtomicInteger wip;

        MergeCompletableObserver(CompletableObserver completableObserver0, CompositeDisposable compositeDisposable0, AtomicInteger atomicInteger0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Iterable sources;

    public CompletableMergeIterable(Iterable iterable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

