package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Predicate;

public final class CompletableOnErrorComplete extends Completable {
    final Predicate predicate;
    final CompletableSource source;

    public CompletableOnErrorComplete(CompletableSource completableSource0, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableOnErrorComplete.1 implements CompletableObserver {
            final CompletableObserver val$s;

            dji.thirdparty.io.reactivex.internal.operators.completable.CompletableOnErrorComplete.1(CompletableOnErrorComplete completableOnErrorComplete0, CompletableObserver completableObserver0) {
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

    }
}

