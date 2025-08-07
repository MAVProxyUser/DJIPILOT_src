package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleCreate extends Single {
    static final class Emitter extends AtomicReference implements SingleEmitter, Disposable {
        final SingleObserver downstream;
        private static final long serialVersionUID;

        Emitter(SingleObserver singleObserver0) {
        }

        @Override  // io.reactivex.SingleEmitter
        public boolean Mm(Throwable throwable0) {
            if(throwable0 == null) {
                throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if(this.get() != DisposableHelper.DISPOSED) {
                Disposable disposable0 = (Disposable)this.getAndSet(DisposableHelper.DISPOSED);
                if(disposable0 != DisposableHelper.DISPOSED) {
                    try {
                        this.downstream.onError(throwable0);
                    }
                    catch(Throwable throwable1) {
                        if(disposable0 != null) {
                            disposable0.dispose();
                        }
                        throw throwable1;
                    }
                    if(disposable0 != null) {
                        disposable0.dispose();
                    }
                    return true;
                }
            }
            return false;
        }

        @Override  // io.reactivex.SingleEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.SingleEmitter, io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.SingleEmitter
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleEmitter
        public void onSuccess(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    final SingleOnSubscribe nnb;

    public SingleCreate(SingleOnSubscribe singleOnSubscribe0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

