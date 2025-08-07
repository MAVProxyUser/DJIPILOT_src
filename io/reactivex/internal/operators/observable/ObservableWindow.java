package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableWindow extends AbstractObservableWithUpstream {
    static final class WindowExactObserver extends AtomicInteger implements Observer, Disposable, Runnable {
        volatile boolean cancelled;
        final int capacityHint;
        final long count;
        final Observer downstream;
        private static final long serialVersionUID;
        long size;
        Disposable upstream;
        UnicastSubject window;

        WindowExactObserver(Observer observer0, long v, int v1) {
            this.downstream = observer0;
            this.count = v;
            this.capacityHint = v1;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            UnicastSubject unicastSubject0 = this.window;
            if(unicastSubject0 != null) {
                this.window = null;
                unicastSubject0.onError(throwable0);
            }
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void run() {
        }
    }

    static final class WindowSkipObserver extends AtomicBoolean implements Observer, Disposable, Runnable {
        volatile boolean cancelled;
        final int capacityHint;
        final long count;
        final Observer downstream;
        long firstEmission;
        long index;
        private static final long serialVersionUID;
        final long skip;
        Disposable upstream;
        final ArrayDeque windows;
        final AtomicInteger wip;

        WindowSkipObserver(Observer observer0, long v, long v1, int v2) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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
            ArrayDeque arrayDeque0 = this.windows;
            long v = this.index;
            long v1 = this.skip;
            if(v % v1 == 0L && !this.cancelled) {
                this.wip.getAndIncrement();
                UnicastSubject unicastSubject0 = UnicastSubject.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.capacityHint, this);
                arrayDeque0.offer(unicastSubject0);
                this.downstream.onNext(unicastSubject0);
            }
            long v2 = this.firstEmission + 1L;
            for(Object object1: arrayDeque0) {
                ((UnicastSubject)object1).onNext(object0);
            }
            if(v2 >= this.count) {
                ((UnicastSubject)arrayDeque0.poll()).onComplete();
                if((arrayDeque0.isEmpty()) && (this.cancelled)) {
                    this.upstream.dispose();
                    return;
                }
                this.firstEmission = v2 - v1;
            }
            else {
                this.firstEmission = v2;
            }
            this.index = v + 1L;
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override
        public void run() {
        }
    }

    final int capacityHint;
    final long count;
    final long skip;

    public ObservableWindow(ObservableSource observableSource0, long v, long v1, int v2) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

