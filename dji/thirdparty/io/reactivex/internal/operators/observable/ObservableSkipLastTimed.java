package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableSkipLastTimed extends AbstractObservableWithUpstream {
    static final class SkipLastTimedObserver extends AtomicInteger implements Observer, Disposable {
        final Observer actual;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final SpscLinkedArrayQueue queue;
        Disposable s;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final long time;
        final TimeUnit unit;

        SkipLastTimedObserver(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, boolean z) {
            this.actual = observer0;
            this.time = v;
            this.unit = timeUnit0;
            this.scheduler = scheduler0;
            this.queue = new SpscLinkedArrayQueue(v1);
            this.delayError = z;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.s.dispose();
                if(this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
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
    final boolean delayError;
    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public ObservableSkipLastTimed(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

