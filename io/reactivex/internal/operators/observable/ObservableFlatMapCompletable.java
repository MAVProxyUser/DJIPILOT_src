package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapCompletable extends AbstractObservableWithUpstream {
    static final class FlatMapCompletableMainObserver extends BasicIntQueueDisposable implements Observer {
        final class InnerObserver extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            InnerObserver(FlatMapCompletableMainObserver observableFlatMapCompletable$FlatMapCompletableMainObserver0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(((Disposable)this.get()));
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

        final boolean delayErrors;
        volatile boolean disposed;
        final Observer downstream;
        final AtomicThrowable errors;
        final Function mapper;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        Disposable upstream;

        FlatMapCompletableMainObserver(Observer observer0, Function function0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.set.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return null;
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final boolean delayErrors;
    final Function mapper;

    public ObservableFlatMapCompletable(ObservableSource observableSource0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new FlatMapCompletableMainObserver(observer0, this.mapper, this.delayErrors));
    }
}

