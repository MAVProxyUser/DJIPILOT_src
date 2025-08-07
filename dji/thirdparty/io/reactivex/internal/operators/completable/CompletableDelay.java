package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public final class CompletableDelay extends Completable {
    final long delay;
    final boolean delayError;
    final Scheduler scheduler;
    final CompletableSource source;
    final TimeUnit unit;

    public CompletableDelay(CompletableSource completableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
        dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDelay.1 completableDelay$10 = new CompletableObserver(new CompositeDisposable(), completableObserver0) {
            final CompletableObserver val$s;
            final CompositeDisposable val$set;

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {

                class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDelay.1.1 implements Runnable {
                    dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDelay.1.1(dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDelay.1 completableDelay$10) {
                    }

                    @Override
                    public void run() {
                        dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDelay.1.this.val$s.onComplete();
                    }
                }

            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
                dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDelay.1.2 completableDelay$1$20 = new Runnable(throwable0) {
                    final Throwable val$e;

                    @Override
                    public void run() {
                    }
                };
                this.val$set.add(CompletableDelay.this.scheduler.scheduleDirect(completableDelay$1$20, (CompletableDelay.this.delayError ? CompletableDelay.this.delay : 0L), CompletableDelay.this.unit));
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                this.val$set.add(disposable0);
                this.val$s.onSubscribe(this.val$set);
            }
        };
        this.source.subscribe(completableDelay$10);
    }
}

