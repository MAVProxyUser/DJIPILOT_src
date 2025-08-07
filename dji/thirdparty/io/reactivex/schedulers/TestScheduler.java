package dji.thirdparty.io.reactivex.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.disposables.Disposables;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

public final class TestScheduler extends Scheduler {
    final class TestWorker extends Worker {
        volatile boolean disposed;

        TestWorker(TestScheduler testScheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public long now(TimeUnit timeUnit0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0) {

            class dji.thirdparty.io.reactivex.schedulers.TestScheduler.TestWorker.2 implements Runnable {
                final TimedRunnable val$timedAction;

                dji.thirdparty.io.reactivex.schedulers.TestScheduler.TestWorker.2(TestWorker testScheduler$TestWorker0, TimedRunnable testScheduler$TimedRunnable0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
            if(this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            long v1 = TestScheduler.this.time + timeUnit0.toNanos(v);
            long v2 = TestScheduler.this.counter;
            TestScheduler.this.counter = 1L + v2;
            TimedRunnable testScheduler$TimedRunnable0 = new TimedRunnable(this, v1, runnable0, v2);
            TestScheduler.this.queue.add(testScheduler$TimedRunnable0);
            return Disposables.fromRunnable(new Runnable(testScheduler$TimedRunnable0) {
                final TimedRunnable val$timedAction;

                {
                    TestWorker.this = testScheduler$TestWorker0;
                    this.val$timedAction = testScheduler$TimedRunnable0;
                    super();
                }

                @Override
                public void run() {
                }
            });
        }
    }

    static final class TimedRunnable implements Comparable {
        final long count;
        final Runnable run;
        final TestWorker scheduler;
        final long time;

        TimedRunnable(TestWorker testScheduler$TestWorker0, long v, Runnable runnable0, long v1) {
        }

        public int compareTo(TimedRunnable testScheduler$TimedRunnable0) {
            return this.time == testScheduler$TimedRunnable0.time ? ObjectHelper.compare(this.count, testScheduler$TimedRunnable0.count) : ObjectHelper.compare(this.time, testScheduler$TimedRunnable0.time);
        }

        @Override
        public int compareTo(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    long counter;
    final Queue queue;
    volatile long time;

    public void advanceTimeBy(long v, TimeUnit timeUnit0) {
    }

    public void advanceTimeTo(long v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public long now(TimeUnit timeUnit0) {
        return timeUnit0.convert(this.time, TimeUnit.NANOSECONDS);
    }

    private void triggerActions(long v) {
    }

    public void triggerActions() {
    }
}

