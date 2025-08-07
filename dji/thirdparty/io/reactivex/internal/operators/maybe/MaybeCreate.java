package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeEmitter;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeOnSubscribe;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Cancellable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCreate extends Maybe {
    static final class Emitter extends AtomicReference implements MaybeEmitter, Disposable {
        final MaybeObserver actual;
        private static final long serialVersionUID;

        Emitter(MaybeObserver maybeObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeEmitter, dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeEmitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeEmitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeEmitter
        public void onSuccess(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeEmitter
        public void setCancellable(Cancellable cancellable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeEmitter
        public void setDisposable(Disposable disposable0) {
        }
    }

    final MaybeOnSubscribe source;

    public MaybeCreate(MaybeOnSubscribe maybeOnSubscribe0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        Emitter maybeCreate$Emitter0 = new Emitter(maybeObserver0);
        maybeObserver0.onSubscribe(maybeCreate$Emitter0);
        try {
            this.source.subscribe(maybeCreate$Emitter0);
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            maybeCreate$Emitter0.onError(throwable0);
        }
    }
}

