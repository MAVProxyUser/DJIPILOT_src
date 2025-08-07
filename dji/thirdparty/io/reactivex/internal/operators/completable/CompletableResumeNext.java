package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;

public final class CompletableResumeNext extends Completable {
    final Function errorMapper;
    final CompletableSource source;

    public CompletableResumeNext(CompletableSource completableSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableResumeNext.1 implements CompletableObserver {
            final CompletableObserver val$s;
            final SequentialDisposable val$sd;

            dji.thirdparty.io.reactivex.internal.operators.completable.CompletableResumeNext.1(CompletableResumeNext completableResumeNext0, CompletableObserver completableObserver0, SequentialDisposable sequentialDisposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {

                class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableResumeNext.1.1 implements CompletableObserver {
                    dji.thirdparty.io.reactivex.internal.operators.completable.CompletableResumeNext.1.1() {
                        dji.thirdparty.io.reactivex.internal.operators.completable.CompletableResumeNext.1.this = completableResumeNext$10;
                        super();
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

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }
}

