package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapMaybe extends AbstractObservableWithUpstream {
    static final class FlatMapMaybeObserver extends AtomicInteger implements Observer, Disposable {
        final class InnerObserver extends AtomicReference implements MaybeObserver, Disposable {
            private static final long serialVersionUID;

            InnerObserver(FlatMapMaybeObserver observableFlatMapMaybe$FlatMapMaybeObserver0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
                FlatMapMaybeObserver.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, throwable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        final AtomicInteger active;
        volatile boolean cancelled;
        final boolean delayErrors;
        final Observer downstream;
        final AtomicThrowable errors;
        final Function mapper;
        final AtomicReference queue;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        Disposable upstream;

        FlatMapMaybeObserver(Observer observer0, Function function0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0, Object object0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0, Throwable throwable0) {
        }

        void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.set.dispose();
        }

        void drain() {
        }

        void drainLoop() {
        }

        SpscLinkedArrayQueue eiW() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final boolean delayErrors;
    final Function mapper;

    public ObservableFlatMapMaybe(ObservableSource observableSource0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

