package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableMergeWithMaybe extends AbstractObservableWithUpstream {
    static final class MergeWithObserver extends AtomicInteger implements Observer, Disposable {
        static final class OtherObserver extends AtomicReference implements MaybeObserver {
            final MergeWithObserver parent;
            private static final long serialVersionUID;

            OtherObserver(MergeWithObserver observableMergeWithMaybe$MergeWithObserver0) {
                this.parent = observableMergeWithMaybe$MergeWithObserver0;
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        volatile boolean disposed;
        final Observer downstream;
        final AtomicThrowable error;
        final AtomicReference mainDisposable;
        volatile boolean mainDone;
        static final int njR;
        static final int njS;
        final OtherObserver otherObserver;
        volatile int otherState;
        volatile SimplePlainQueue queue;
        private static final long serialVersionUID;
        Object singleItem;

        MergeWithObserver(Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
            if(this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }

        void drainLoop() {
        }

        SimplePlainQueue eiZ() {
            SimplePlainQueue simplePlainQueue0 = this.queue;
            if(simplePlainQueue0 == null) {
                simplePlainQueue0 = new SpscLinkedArrayQueue(0x80);
                this.queue = simplePlainQueue0;
            }
            return simplePlainQueue0;
        }

        void fK(Object object0) {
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

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
            if(this.error.addThrowable(throwable0)) {
                DisposableHelper.dispose(this.mainDisposable);
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }
    }

    final MaybeSource other;

    public ObservableMergeWithMaybe(Observable observable0, MaybeSource maybeSource0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

