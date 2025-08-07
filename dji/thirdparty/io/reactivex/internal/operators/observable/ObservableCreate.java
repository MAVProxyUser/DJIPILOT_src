package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableEmitter;
import dji.thirdparty.io.reactivex.ObservableOnSubscribe;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Cancellable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCreate extends Observable {
    static final class CreateEmitter extends AtomicReference implements ObservableEmitter, Disposable {
        final Observer observer;
        private static final long serialVersionUID;

        CreateEmitter(Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter, dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter
        public ObservableEmitter serialize() {
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter
        public void setCancellable(Cancellable cancellable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter
        public void setDisposable(Disposable disposable0) {
        }
    }

    static final class SerializedEmitter extends AtomicInteger implements ObservableEmitter {
        volatile boolean done;
        final ObservableEmitter emitter;
        final AtomicThrowable error;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;

        SerializedEmitter(ObservableEmitter observableEmitter0) {
        }

        void drain() {
            if(this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }

        void drainLoop() {
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter
        public ObservableEmitter serialize() {
            return this;
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter
        public void setCancellable(Cancellable cancellable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableEmitter
        public void setDisposable(Disposable disposable0) {
        }
    }

    final ObservableOnSubscribe source;

    public ObservableCreate(ObservableOnSubscribe observableOnSubscribe0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

