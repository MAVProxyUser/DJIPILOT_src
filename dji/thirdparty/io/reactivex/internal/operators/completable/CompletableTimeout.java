package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CompletableTimeout extends Completable {
    final CompletableSource other;
    final Scheduler scheduler;
    final CompletableSource source;
    final long timeout;
    final TimeUnit unit;

    public CompletableTimeout(CompletableSource completableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, CompletableSource completableSource1) {
        this.source = completableSource0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.other = completableSource1;
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.1 implements Runnable {
            final AtomicBoolean val$once;
            final CompletableObserver val$s;
            final CompositeDisposable val$set;

            dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.1(CompletableTimeout completableTimeout0, AtomicBoolean atomicBoolean0, CompositeDisposable compositeDisposable0, CompletableObserver completableObserver0) {
            }

            @Override
            public void run() {

                class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.1.1 implements CompletableObserver {
                    dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.1.1(dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.1 completableTimeout$10) {
                    }

                    @Override  // dji.thirdparty.io.reactivex.CompletableObserver
                    public void onComplete() {
                        dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.1.this.val$set.dispose();
                        dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.1.this.val$s.onComplete();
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


        class dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.2 implements CompletableObserver {
            final AtomicBoolean val$once;
            final CompletableObserver val$s;
            final CompositeDisposable val$set;

            dji.thirdparty.io.reactivex.internal.operators.completable.CompletableTimeout.2(CompletableTimeout completableTimeout0, CompositeDisposable compositeDisposable0, AtomicBoolean atomicBoolean0, CompletableObserver completableObserver0) {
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

