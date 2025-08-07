package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCreate extends Observable {
    static final class CreateEmitter extends AtomicReference implements ObservableEmitter, Disposable {
        final Observer observer;
        private static final long serialVersionUID;

        CreateEmitter(Observer observer0) {
        }

        @Override  // io.reactivex.ObservableEmitter
        public boolean Mm(Throwable throwable0) {
            if(throwable0 == null) {
                throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if(!this.isDisposed()) {
                try {
                    this.observer.onError(throwable0);
                }
                catch(Throwable throwable1) {
                    this.dispose();
                    throw throwable1;
                }
                this.dispose();
                return true;
            }
            return false;
        }

        @Override  // io.reactivex.ObservableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
            DisposableHelper.set(this, disposable0);
        }

        @Override  // io.reactivex.ObservableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.ObservableEmitter
        public ObservableEmitter eik() {
            return new SerializedEmitter(this);
        }

        @Override  // io.reactivex.ObservableEmitter, io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override
        public String toString() {
            return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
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

        @Override  // io.reactivex.ObservableEmitter
        public boolean Mm(Throwable throwable0) {
            if(!this.emitter.isDisposed() && !this.done) {
                if(throwable0 == null) {
                    throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if(this.error.addThrowable(throwable0)) {
                    this.done = true;
                    this.drain();
                    return true;
                }
            }
            return false;
        }

        @Override  // io.reactivex.ObservableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
            this.emitter.Wwwwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }

        @Override  // io.reactivex.ObservableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        }

        void drain() {
        }

        void drainLoop() {
        }

        @Override  // io.reactivex.ObservableEmitter
        public ObservableEmitter eik() {
        }

        @Override  // io.reactivex.ObservableEmitter
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // io.reactivex.Emitter
        public void onError(Throwable throwable0) {
            if(!this.Mm(throwable0)) {
                RxJavaPlugins.onError(throwable0);
            }
        }

        @Override  // io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    final ObservableOnSubscribe nlL;

    public ObservableCreate(ObservableOnSubscribe observableOnSubscribe0) {
        this.nlL = observableOnSubscribe0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

