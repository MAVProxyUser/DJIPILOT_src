package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver;
import dji.thirdparty.io.reactivex.internal.queue.MpscLinkedQueue;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.subjects.UnicastSubject;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowTimed extends AbstractObservableWithUpstream {
    static final class WindowExactBoundedObserver extends QueueDrainObserver implements Disposable {
        static final class ConsumerIndexHolder implements Runnable {
            final long index;
            final WindowExactBoundedObserver parent;

            ConsumerIndexHolder(long v, WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver0) {
                this.index = v;
                this.parent = observableWindowTimed$WindowExactBoundedObserver0;
            }

            @Override
            public void run() {
                WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver0 = this.parent;
                if(WindowExactBoundedObserver.access$000(observableWindowTimed$WindowExactBoundedObserver0)) {
                    observableWindowTimed$WindowExactBoundedObserver0.terminated = true;
                    observableWindowTimed$WindowExactBoundedObserver0.disposeTimer();
                }
                else {
                    WindowExactBoundedObserver.access$100(observableWindowTimed$WindowExactBoundedObserver0).offer(this);
                }
                if(observableWindowTimed$WindowExactBoundedObserver0.enter()) {
                    observableWindowTimed$WindowExactBoundedObserver0.drainLoop();
                }
            }
        }

        final int bufferSize;
        long count;
        final long maxSize;
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        Disposable s;
        final Scheduler scheduler;
        volatile boolean terminated;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;
        UnicastSubject window;
        Worker worker;

        WindowExactBoundedObserver(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, long v2, boolean z) {
            super(observer0, new MpscLinkedQueue());
            this.timer = new AtomicReference();
            this.timespan = v;
            this.unit = timeUnit0;
            this.scheduler = scheduler0;
            this.bufferSize = v1;
            this.maxSize = v2;
            this.restartTimerOnMaxSize = z;
        }

        static boolean access$000(WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver0) {
        }

        static SimpleQueue access$100(WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
        }

        void disposeTimer() {
            DisposableHelper.dispose(this.timer);
        }

        void drainLoop() {
            MpscLinkedQueue mpscLinkedQueue0 = (MpscLinkedQueue)this.queue;
            Observer observer0 = this.actual;
            UnicastSubject unicastSubject0 = this.window;
            int v = 1;
            while(true) {
            label_4:
                if(this.terminated) {
                    this.s.dispose();
                    mpscLinkedQueue0.clear();
                    this.disposeTimer();
                    return;
                }
                boolean z = this.done;
                Object object0 = mpscLinkedQueue0.poll();
                int v1 = object0 == null ? 1 : 0;
                if((z) && (v1 != 0 || ((object0 instanceof ConsumerIndexHolder)))) {
                    this.window = null;
                    mpscLinkedQueue0.clear();
                    this.disposeTimer();
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        unicastSubject0.onError(throwable0);
                        return;
                    }
                    unicastSubject0.onComplete();
                    return;
                }
                if(v1 != 0) {
                    v = this.leave(-v);
                    if(v != 0) {
                        goto label_4;
                    }
                    return;
                }
                if((object0 instanceof ConsumerIndexHolder)) {
                    if(this.producerIndex != ((ConsumerIndexHolder)object0).index) {
                        goto label_4;
                    }
                    unicastSubject0 = UnicastSubject.create(this.bufferSize);
                    this.window = unicastSubject0;
                    observer0.onNext(unicastSubject0);
                    goto label_4;
                }
                unicastSubject0.onNext(NotificationLite.getValue(object0));
                long v2 = this.count + 1L;
                if(v2 >= this.maxSize) {
                    ++this.producerIndex;
                    this.count = 0L;
                    unicastSubject0.onComplete();
                    unicastSubject0 = UnicastSubject.create(this.bufferSize);
                    this.window = unicastSubject0;
                    this.actual.onNext(unicastSubject0);
                    if(!this.restartTimerOnMaxSize) {
                        goto label_4;
                    }
                    Disposable disposable0 = (Disposable)this.timer.get();
                    disposable0.dispose();
                    Disposable disposable1 = this.worker.schedulePeriodically(new ConsumerIndexHolder(this.producerIndex, this), this.timespan, this.timespan, this.unit);
                    if(this.timer.compareAndSet(disposable0, disposable1)) {
                        goto label_4;
                    }
                    disposable1.dispose();
                    goto label_4;
                }
                this.count = v2;
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            this.done = true;
            if(this.enter()) {
                this.drainLoop();
            }
            this.disposeTimer();
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class WindowExactUnboundedObserver extends QueueDrainObserver implements Observer, Disposable, Runnable {
        static final Object NEXT;
        final int bufferSize;
        Disposable s;
        final Scheduler scheduler;
        volatile boolean terminated;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;
        UnicastSubject window;

        static {
        }

        WindowExactUnboundedObserver(Observer observer0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
        }

        void disposeTimer() {
        }

        void drainLoop() {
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

        @Override
        public void run() {
        }
    }

    static final class WindowSkipObserver extends QueueDrainObserver implements Disposable, Runnable {
        static final class SubjectWork {
            final boolean open;
            final UnicastSubject w;

            SubjectWork(UnicastSubject unicastSubject0, boolean z) {
            }
        }

        final int bufferSize;
        Disposable s;
        volatile boolean terminated;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        final List windows;
        final Worker worker;

        WindowSkipObserver(Observer observer0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0, int v2) {
            super(observer0, new MpscLinkedQueue());
            this.timespan = v;
            this.timeskip = v1;
            this.unit = timeUnit0;
            this.worker = scheduler$Worker0;
            this.bufferSize = v2;
            this.windows = new LinkedList();
        }

        void complete(UnicastSubject unicastSubject0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeWorker() {
            this.worker.dispose();
        }

        void drainLoop() {

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowSkipObserver.2 implements Runnable {
                final UnicastSubject val$w;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowSkipObserver.2(UnicastSubject unicastSubject0) {
                    WindowSkipObserver.this = observableWindowTimed$WindowSkipObserver0;
                    this.val$w = unicastSubject0;
                    super();
                }

                @Override
                public void run() {
                }
            }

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

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowSkipObserver.1 implements Runnable {
                final UnicastSubject val$w;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowSkipObserver.1(WindowSkipObserver observableWindowTimed$WindowSkipObserver0, UnicastSubject unicastSubject0) {
                }

                @Override
                public void run() {
                }
            }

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

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

