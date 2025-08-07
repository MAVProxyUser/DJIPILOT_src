package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapMaybe extends AbstractObservableWithUpstream {
    static final class FlatMapMaybeObserver extends AtomicInteger implements Observer, Disposable {
        final class InnerObserver extends AtomicReference implements MaybeObserver, Disposable {
            private static final long serialVersionUID;

            InnerObserver(FlatMapMaybeObserver observableFlatMapMaybe$FlatMapMaybeObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapMaybeObserver.this.innerComplete(this);
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        final AtomicInteger active;
        final Observer actual;
        volatile boolean cancelled;
        Disposable d;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final Function mapper;
        final AtomicReference queue;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        FlatMapMaybeObserver(Observer observer0, Function function0, boolean z) {
        }

        void clear() {
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = (SpscLinkedArrayQueue)this.queue.get();
            if(spscLinkedArrayQueue0 != null) {
                spscLinkedArrayQueue0.clear();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            this.d.dispose();
            this.set.dispose();
        }

        void drain() {
        }

        void drainLoop() {
        }

        SpscLinkedArrayQueue getOrCreateQueue() {
            SpscLinkedArrayQueue spscLinkedArrayQueue1;
            do {
                SpscLinkedArrayQueue spscLinkedArrayQueue0 = (SpscLinkedArrayQueue)this.queue.get();
                if(spscLinkedArrayQueue0 != null) {
                    return spscLinkedArrayQueue0;
                }
                spscLinkedArrayQueue1 = new SpscLinkedArrayQueue(0x80);
            }
            while(!this.queue.compareAndSet(null, spscLinkedArrayQueue1));
            return spscLinkedArrayQueue1;
        }

        void innerComplete(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0) {
        }

        void innerError(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0, Throwable throwable0) {
        }

        void innerSuccess(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0, Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final boolean delayErrors;
    final Function mapper;

    public ObservableFlatMapMaybe(ObservableSource observableSource0, Function function0, boolean z) {
        super(observableSource0);
        this.mapper = function0;
        this.delayErrors = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

