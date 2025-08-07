package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.subjects.UnicastSubject;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowTimed extends AbstractObservableWithUpstream {
    static final class WindowExactBoundedObserver extends QueueDrainObserver implements Disposable {
        static final class ConsumerIndexHolder implements Runnable {
            final long index;
            final WindowExactBoundedObserver nmG;

            ConsumerIndexHolder(long v, WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver0) {
                this.index = v;
                this.nmG = observableWindowTimed$WindowExactBoundedObserver0;
            }

            @Override
            public void run() {
            }
        }

        final int bufferSize;
        long count;
        final long maxSize;
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        final Scheduler scheduler;
        volatile boolean terminated;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;
        Disposable upstream;
        UnicastSubject window;
        final Worker worker;

        WindowExactBoundedObserver(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, long v2, boolean z) {
        }

        static SimplePlainQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeTimer() {
        }

        void drainLoop() {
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
            if(this.terminated) {
                return;
            }
            if(this.fastEnter()) {
                UnicastSubject unicastSubject0 = this.window;
                unicastSubject0.onNext(object0);
                long v = this.count + 1L;
                if(v >= this.maxSize) {
                    ++this.producerIndex;
                    this.count = 0L;
                    unicastSubject0.onComplete();
                    UnicastSubject unicastSubject1 = UnicastSubject.WF(this.bufferSize);
                    this.window = unicastSubject1;
                    this.downstream.onNext(unicastSubject1);
                    if(this.restartTimerOnMaxSize) {
                        ((Disposable)this.timer.get()).dispose();
                        ConsumerIndexHolder observableWindowTimed$WindowExactBoundedObserver$ConsumerIndexHolder0 = new ConsumerIndexHolder(this.producerIndex, this);
                        Disposable disposable0 = this.worker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableWindowTimed$WindowExactBoundedObserver$ConsumerIndexHolder0, this.timespan, this.timespan, this.unit);
                        DisposableHelper.replace(this.timer, disposable0);
                    }
                }
                else {
                    this.count = v;
                }
                if(this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                this.queue.offer(NotificationLite.next(object0));
                if(!this.enter()) {
                    return;
                }
            }
            this.drainLoop();
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class WindowExactUnboundedObserver extends QueueDrainObserver implements Observer, Disposable, Runnable {
        static final Object NEXT;
        final int bufferSize;
        final Scheduler scheduler;
        volatile boolean terminated;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;
        Disposable upstream;
        UnicastSubject window;

        static {
        }

        WindowExactUnboundedObserver(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeTimer() {
        }

        void drainLoop() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.terminated) {
                return;
            }
            if(this.fastEnter()) {
                this.window.onNext(object0);
                if(this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                this.queue.offer(NotificationLite.next(object0));
                if(!this.enter()) {
                    return;
                }
            }
            this.drainLoop();
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void run() {
            if(this.cancelled) {
                this.terminated = true;
                this.disposeTimer();
            }
            this.queue.offer(WindowExactUnboundedObserver.NEXT);
            if(this.enter()) {
                this.drainLoop();
            }
        }
    }

    static final class WindowSkipObserver extends QueueDrainObserver implements Disposable, Runnable {
        final class CompletionTask implements Runnable {
            private final UnicastSubject nmD;
            final WindowSkipObserver nmH;

            CompletionTask(UnicastSubject unicastSubject0) {
                this.nmD = unicastSubject0;
            }

            @Override
            public void run() {
            }
        }

        static final class SubjectWork {
            final UnicastSubject nmD;
            final boolean open;

            SubjectWork(UnicastSubject unicastSubject0, boolean z) {
                this.nmD = unicastSubject0;
                this.open = z;
            }
        }

        final int bufferSize;
        volatile boolean terminated;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        Disposable upstream;
        final List windows;
        final Worker worker;

        WindowSkipObserver(Observer observer0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0, int v2) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnicastSubject unicastSubject0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeWorker() {
            this.worker.dispose();
        }

        void drainLoop() {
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

        @Override
        public void run() {
        }
    }

    final int bufferSize;
    final long maxSize;
    final boolean restartTimerOnMaxSize;
    final Scheduler scheduler;
    final long timeskip;
    final long timespan;
    final TimeUnit unit;

    public ObservableWindowTimed(ObservableSource observableSource0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, long v2, int v3, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        SerializedObserver serializedObserver0 = new SerializedObserver(observer0);
        if(this.timespan == this.timeskip) {
            if(this.maxSize == 0x7FFFFFFFFFFFFFFFL) {
                this.source.subscribe(new WindowExactUnboundedObserver(serializedObserver0, this.timespan, this.unit, this.scheduler, this.bufferSize));
                return;
            }
            this.source.subscribe(new WindowExactBoundedObserver(serializedObserver0, this.timespan, this.unit, this.scheduler, this.bufferSize, this.maxSize, this.restartTimerOnMaxSize));
            return;
        }
        ObservableSource observableSource0 = this.source;
        Worker scheduler$Worker0 = this.scheduler.eil();
        observableSource0.subscribe(new WindowSkipObserver(serializedObserver0, this.timespan, this.timeskip, this.unit, scheduler$Worker0, this.bufferSize));
    }
}

