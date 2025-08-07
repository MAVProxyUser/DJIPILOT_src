package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableEmitter;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableOnSubscribe;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Cancellable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableCreate extends Completable {
    static final class Emitter extends AtomicReference implements CompletableEmitter, Disposable {
        final CompletableObserver actual;
        private static final long serialVersionUID;

        Emitter(CompletableObserver completableObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableEmitter, dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableEmitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableEmitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableEmitter
        public void setCancellable(Cancellable cancellable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableEmitter
        public void setDisposable(Disposable disposable0) {
            DisposableHelper.set(this, disposable0);
        }
    }

    final CompletableOnSubscribe source;

    public CompletableCreate(CompletableOnSubscribe completableOnSubscribe0) {
        this.source = completableOnSubscribe0;
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

