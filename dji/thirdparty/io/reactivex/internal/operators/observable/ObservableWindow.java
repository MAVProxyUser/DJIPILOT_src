package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.subjects.UnicastSubject;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableWindow extends AbstractObservableWithUpstream {
    static final class WindowExactObserver extends AtomicInteger implements Observer, Disposable, Runnable {
        final Observer actual;
        volatile boolean cancelled;
        final int capacityHint;
        final long count;
        Disposable s;
        private static final long serialVersionUID;
        long size;
        UnicastSubject window;

        WindowExactObserver(Observer observer0, long v, int v1) {
            this.actual = observer0;
            this.count = v;
            this.capacityHint = v1;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            UnicastSubject unicastSubject0 = this.window;
            if(unicastSubject0 == null && !this.cancelled) {
                unicastSubject0 = UnicastSubject.create(this.capacityHint, this);
                this.window = unicastSubject0;
                this.actual.onNext(unicastSubject0);
            }
            if(unicastSubject0 != null) {
                unicastSubject0.onNext(object0);
                long v = this.size + 1L;
                this.size = v;
                if(v >= this.count) {
                    this.size = 0L;
                    this.window = null;
                    unicastSubject0.onComplete();
                    if(this.cancelled) {
                        this.s.dispose();
                    }
                }
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void run() {
        }
    }

    static final class WindowSkipObserver extends AtomicBoolean implements Observer, Disposable, Runnable {
        final Observer actual;
        volatile boolean cancelled;
        final int capacityHint;
        final long count;
        long firstEmission;
        long index;
        Disposable s;
        private static final long serialVersionUID;
        final long skip;
        final ArrayDeque windows;
        final AtomicInteger wip;

        WindowSkipObserver(Observer observer0, long v, long v1, int v2) {
            this.wip = new AtomicInteger();
            this.actual = observer0;
            this.count = v;
            this.skip = v1;
            this.capacityHint = v2;
            this.windows = new ArrayDeque();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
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

        @Override
        public void run() {
        }
    }

    final int capacityHint;
    final long count;
    final long skip;

    public ObservableWindow(ObservableSource observableSource0, long v, long v1, int v2) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

