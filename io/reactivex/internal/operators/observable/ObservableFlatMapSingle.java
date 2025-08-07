package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapSingle extends AbstractObservableWithUpstream {
    static final class FlatMapSingleObserver extends AtomicInteger implements Observer, Disposable {
        final class InnerObserver extends AtomicReference implements SingleObserver, Disposable {
            private static final long serialVersionUID;

            InnerObserver(FlatMapSingleObserver observableFlatMapSingle$FlatMapSingleObserver0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
                FlatMapSingleObserver.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, throwable0);
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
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

        FlatMapSingleObserver(Observer observer0, Function function0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMapSingle$FlatMapSingleObserver$InnerObserver0, Object object0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMapSingle$FlatMapSingleObserver$InnerObserver0, Throwable throwable0) {
        }

        void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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
            this.active.decrementAndGet();
            if(this.errors.addThrowable(throwable0)) {
                if(!this.delayErrors) {
                    this.set.dispose();
                }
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
        }
    }

    final boolean delayErrors;
    final Function mapper;

    public ObservableFlatMapSingle(ObservableSource observableSource0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

