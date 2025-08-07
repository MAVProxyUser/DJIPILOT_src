package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCreate extends Maybe {
    static final class Emitter extends AtomicReference implements MaybeEmitter, Disposable {
        final MaybeObserver downstream;
        private static final long serialVersionUID;

        Emitter(MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.MaybeEmitter
        public boolean Mm(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.MaybeEmitter, io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeEmitter
        public void onComplete() {
            if(this.get() != DisposableHelper.DISPOSED) {
                Disposable disposable0 = (Disposable)this.getAndSet(DisposableHelper.DISPOSED);
                if(disposable0 != DisposableHelper.DISPOSED) {
                    try {
                        this.downstream.onComplete();
                    }
                    catch(Throwable throwable0) {
                        if(disposable0 != null) {
                            disposable0.dispose();
                        }
                        throw throwable0;
                    }
                    if(disposable0 != null) {
                        disposable0.dispose();
                        return;
                    }
                }
            }
        }

        @Override  // io.reactivex.MaybeEmitter
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeEmitter
        public void onSuccess(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    final MaybeOnSubscribe nkM;

    public MaybeCreate(MaybeOnSubscribe maybeOnSubscribe0) {
        this.nkM = maybeOnSubscribe0;
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

