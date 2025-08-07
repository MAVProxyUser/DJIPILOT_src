package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class TrampolineScheduler extends Scheduler {
    static final class SleepingRunnable implements Runnable {
        private final long execTime;
        private final TrampolineWorker nov;
        private final Runnable run;

        SleepingRunnable(Runnable runnable0, TrampolineWorker trampolineScheduler$TrampolineWorker0, long v) {
            this.run = runnable0;
            this.nov = trampolineScheduler$TrampolineWorker0;
            this.execTime = v;
        }

        @Override
        public void run() {
        }
    }

    static final class TimedRunnable implements Comparable {
        final int count;
        volatile boolean disposed;
        final long execTime;
        final Runnable run;

        TimedRunnable(Runnable runnable0, Long long0, int v) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimedRunnable trampolineScheduler$TimedRunnable0) {
            int v = ObjectHelper.compare(this.execTime, trampolineScheduler$TimedRunnable0.execTime);
            return v == 0 ? ObjectHelper.compare(this.count, trampolineScheduler$TimedRunnable0.count) : v;
        }

        @Override
        public int compareTo(Object object0) {
        }
    }

    static final class TrampolineWorker extends Worker implements Disposable {
        final class AppendToQueueTask implements Runnable {
            final TimedRunnable now;
            final TrampolineWorker nox;

            AppendToQueueTask(TrampolineWorker trampolineScheduler$TrampolineWorker0, TimedRunnable trampolineScheduler$TimedRunnable0) {
            }

            @Override
            public void run() {
                this.now.disposed = true;
                this.nox.queue.remove(this.now);
            }
        }

        final AtomicInteger counter;
        volatile boolean disposed;
        final PriorityBlockingQueue queue;
        private final AtomicInteger wip;

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwww(Runnable runnable0) {
        }

        Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v) {
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    private static final TrampolineScheduler nou;

    static {
        TrampolineScheduler.nou = new TrampolineScheduler();
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwww(Runnable runnable0) {
        RxJavaPlugins.onSchedule(runnable0).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override  // io.reactivex.Scheduler
    public Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
    }

    public static TrampolineScheduler ejA() {
    }
}

