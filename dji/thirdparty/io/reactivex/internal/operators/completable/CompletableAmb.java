package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CompletableAmb extends Completable {
    private final CompletableSource[] sources;
    private final Iterable sourcesIterable;

    public CompletableAmb(CompletableSource[] arr_completableSource, Iterable iterable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableAmb.1 implements CompletableObserver {
            final AtomicBoolean val$once;
            final CompletableObserver val$s;
            final CompositeDisposable val$set;

            dji.thirdparty.io.reactivex.internal.operators.completable.CompletableAmb.1(CompletableAmb completableAmb0, AtomicBoolean atomicBoolean0, CompositeDisposable compositeDisposable0, CompletableObserver completableObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
                if(this.val$once.compareAndSet(false, true)) {
                    this.val$set.dispose();
                    this.val$s.onComplete();
                }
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

