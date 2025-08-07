package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableTakeLastTimed extends AbstractObservableWithUpstream {
    static final class TakeLastTimedObserver extends AtomicBoolean implements Observer, Disposable {
        volatile boolean cancelled;
        final long count;
        final boolean delayError;
        final Observer downstream;
        Throwable error;
        final SpscLinkedArrayQueue queue;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final long time;
        final TimeUnit unit;
        Disposable upstream;

        TakeLastTimedObserver(Observer observer0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2, boolean z) {
            this.downstream = observer0;
            this.count = v;
            this.time = v1;
            this.unit = timeUnit0;
            this.scheduler = scheduler0;
            this.queue = new SpscLinkedArrayQueue(v2);
            this.delayError = z;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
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

    final int bufferSize;
    final long count;
    final boolean delayError;
    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public ObservableTakeLastTimed(ObservableSource observableSource0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

