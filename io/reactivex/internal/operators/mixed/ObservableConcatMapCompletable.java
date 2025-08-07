package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatMapCompletable extends Completable {
    static final class ConcatMapCompletableObserver extends AtomicInteger implements Observer, Disposable {
        static final class ConcatMapInnerObserver extends AtomicReference implements CompletableObserver {
            final ConcatMapCompletableObserver parent;
            private static final long serialVersionUID;

            ConcatMapInnerObserver(ConcatMapCompletableObserver observableConcatMapCompletable$ConcatMapCompletableObserver0) {
            }

            void dispose() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        volatile boolean active;
        volatile boolean disposed;
        volatile boolean done;
        final CompletableObserver downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final ConcatMapInnerObserver inner;
        final Function mapper;
        final int prefetch;
        SimpleQueue queue;
        private static final long serialVersionUID;
        Disposable upstream;

        ConcatMapCompletableObserver(CompletableObserver completableObserver0, Function function0, ErrorMode errorMode0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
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
                if(this.errorMode != ErrorMode.IMMEDIATE) {
                    this.done = true;
                    this.drain();
                    return;
                }
                this.disposed = true;
                this.inner.dispose();
                Throwable throwable1 = this.errors.terminate();
                if(throwable1 != ExceptionHelper.TERMINATED) {
                    this.downstream.onError(throwable1);
                }
                if(this.getAndIncrement() == 0) {
                    this.queue.clear();
                    return;
                }
            }
            else {
                RxJavaPlugins.onError(throwable0);
            }
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final Observable nlq;
    final int prefetch;

    public ObservableConcatMapCompletable(Observable observable0, Function function0, ErrorMode errorMode0, int v) {
        this.nlq = observable0;
        this.mapper = function0;
        this.errorMode = errorMode0;
        this.prefetch = v;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

