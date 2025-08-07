package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableTakeLastTimed extends AbstractObservableWithUpstream {
    static final class TakeLastTimedObserver extends AtomicBoolean implements Observer, Disposable {
        final Observer actual;
        volatile boolean cancelled;
        final long count;
        Disposable d;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final SpscLinkedArrayQueue queue;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final long time;
        final TimeUnit unit;

        TakeLastTimedObserver(Observer observer0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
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
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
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

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

