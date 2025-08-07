package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableCreate extends Completable {
    static final class Emitter extends AtomicReference implements CompletableEmitter, Disposable {
        final CompletableObserver downstream;
        private static final long serialVersionUID;

        Emitter(CompletableObserver completableObserver0) {
            this.downstream = completableObserver0;
        }

        @Override  // io.reactivex.CompletableEmitter
        public boolean Mm(Throwable throwable0) {
        }

        @Override  // io.reactivex.CompletableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.CompletableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.CompletableEmitter, io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableEmitter
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableEmitter
        public void onError(Throwable throwable0) {
        }

        @Override
        public String toString() {
        }
    }

    final CompletableOnSubscribe niF;

    public CompletableCreate(CompletableOnSubscribe completableOnSubscribe0) {
        this.niF = completableOnSubscribe0;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

