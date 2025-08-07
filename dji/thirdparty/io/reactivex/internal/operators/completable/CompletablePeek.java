package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.disposables.Disposables;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;

public final class CompletablePeek extends Completable {
    final Action onAfterTerminate;
    final Action onComplete;
    final Action onDispose;
    final Consumer onError;
    final Consumer onSubscribe;
    final Action onTerminate;
    final CompletableSource source;

    public CompletablePeek(CompletableSource completableSource0, Consumer consumer0, Consumer consumer1, Action action0, Action action1, Action action2, Action action3) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.completable.CompletablePeek.1 implements CompletableObserver {
            final CompletableObserver val$s;

            dji.thirdparty.io.reactivex.internal.operators.completable.CompletablePeek.1(CompletablePeek completablePeek0, CompletableObserver completableObserver0) {
            }

            void doAfter() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                try {
                    CompletablePeek.this.onSubscribe.accept(disposable0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    disposable0.dispose();
                    EmptyDisposable.error(throwable0, this.val$s);
                    return;
                }
                Disposable disposable1 = Disposables.fromRunnable(new Runnable(disposable0) {
                    final Disposable val$d;

                    {
                        dji.thirdparty.io.reactivex.internal.operators.completable.CompletablePeek.1.this = completablePeek$10;
                        this.val$d = disposable0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                });
                this.val$s.onSubscribe(disposable1);
            }
        }

    }
}

