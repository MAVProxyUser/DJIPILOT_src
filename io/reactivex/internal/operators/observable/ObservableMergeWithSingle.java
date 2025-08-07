package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableMergeWithSingle extends AbstractObservableWithUpstream {
    static final class MergeWithObserver extends AtomicInteger implements Observer, Disposable {
        static final class OtherObserver extends AtomicReference implements SingleObserver {
            final MergeWithObserver parent;
            private static final long serialVersionUID;

            OtherObserver(MergeWithObserver observableMergeWithSingle$MergeWithObserver0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
                this.parent.otherError(throwable0);
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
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
            if(this.compareAndSet(0, 1)) {
                this.downstream.onNext(object0);
                this.otherState = 2;
            }
            else {
                this.singleItem = object0;
                this.otherState = 1;
                if(this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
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

        void otherError(Throwable throwable0) {
        }
    }

    final SingleSource other;

    public ObservableMergeWithSingle(Observable observable0, SingleSource singleSource0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

