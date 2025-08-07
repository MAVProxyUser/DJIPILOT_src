package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatMapMaybe extends Observable {
    static final class ConcatMapMaybeMainObserver extends AtomicInteger implements Observer, Disposable {
        static final class ConcatMapMaybeObserver extends AtomicReference implements MaybeObserver {
            final ConcatMapMaybeMainObserver parent;
            private static final long serialVersionUID;

            ConcatMapMaybeObserver(ConcatMapMaybeMainObserver observableConcatMapMaybe$ConcatMapMaybeMainObserver0) {
                this.parent = observableConcatMapMaybe$ConcatMapMaybeMainObserver0;
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
                this.parent.innerError(throwable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
                this.parent.fL(object0);
            }
        }

        static final int STATE_ACTIVE;
        static final int STATE_INACTIVE;
        volatile boolean cancelled;
        volatile boolean done;
        final Observer downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final ConcatMapMaybeObserver inner;
        Object item;
        final Function mapper;
        static final int nlm;
        final SimplePlainQueue queue;
        private static final long serialVersionUID;
        volatile int state;
        Disposable upstream;

        ConcatMapMaybeMainObserver(Observer observer0, Function function0, int v, ErrorMode errorMode0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        void fL(Object object0) {
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.errors.addThrowable(throwable0)) {
                if(this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.dispose();
                }
                this.done = true;
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final Observable nlq;
    final int prefetch;

    public ObservableConcatMapMaybe(Observable observable0, Function function0, ErrorMode errorMode0, int v) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

