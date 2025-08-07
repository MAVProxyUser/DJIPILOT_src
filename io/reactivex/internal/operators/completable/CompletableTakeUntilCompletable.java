package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableTakeUntilCompletable extends Completable {
    static final class TakeUntilMainObserver extends AtomicReference implements CompletableObserver, Disposable {
        static final class OtherObserver extends AtomicReference implements CompletableObserver {
            final TakeUntilMainObserver parent;
            private static final long serialVersionUID;

            OtherObserver(TakeUntilMainObserver completableTakeUntilCompletable$TakeUntilMainObserver0) {
                this.parent = completableTakeUntilCompletable$TakeUntilMainObserver0;
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final CompletableObserver downstream;
        final AtomicBoolean once;
        final OtherObserver other;
        private static final long serialVersionUID;

        TakeUntilMainObserver(CompletableObserver completableObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
            if(this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
            if(this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.other);
                this.downstream.onComplete();
            }
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            if(this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.other);
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Completable niQ;
    final CompletableSource other;

    public CompletableTakeUntilCompletable(Completable completable0, CompletableSource completableSource0) {
        this.niQ = completable0;
        this.other = completableSource0;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
        TakeUntilMainObserver completableTakeUntilCompletable$TakeUntilMainObserver0 = new TakeUntilMainObserver(completableObserver0);
        completableObserver0.onSubscribe(completableTakeUntilCompletable$TakeUntilMainObserver0);
        this.other.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableTakeUntilCompletable$TakeUntilMainObserver0.other);
        this.niQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableTakeUntilCompletable$TakeUntilMainObserver0);
    }
}

