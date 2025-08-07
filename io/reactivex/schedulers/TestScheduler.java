package io.reactivex.schedulers;

import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

public final class TestScheduler extends Scheduler {
    final class TestWorker extends Worker {
        final class QueueRemove implements Runnable {
            final TimedRunnable npM;
            final TestWorker npN;

            QueueRemove(TimedRunnable testScheduler$TimedRunnable0) {
                this.npM = testScheduler$TimedRunnable0;
            }

            @Override
            public void run() {
            }
        }

        volatile boolean disposed;
        final TestScheduler npL;

        TestWorker(TestScheduler testScheduler0) {
        }

        @Override  // io.reactivex.Scheduler$Worker
        public Disposable Wwwwwwwwwwwww(Runnable runnable0) {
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

        @Override  // io.reactivex.Scheduler$Worker
        public long now(TimeUnit timeUnit0) {
        }
    }

    static final class TimedRunnable implements Comparable {
        final long count;
        final TestWorker npO;
        final Runnable run;
        final long time;

        TimedRunnable(TestWorker testScheduler$TestWorker0, long v, Runnable runnable0, long v1) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimedRunnable testScheduler$TimedRunnable0) {
        }

        @Override
        public int compareTo(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TimedRunnable)object0));
        }

        @Override
        public String toString() {
        }
    }

    long counter;
    final Queue queue;
    volatile long time;

    public TestScheduler() {
    }

    public TestScheduler(long v, TimeUnit timeUnit0) {
        this.queue = new PriorityBlockingQueue(11);
        this.time = timeUnit0.toNanos(v);
    }

    public void advanceTimeBy(long v, TimeUnit timeUnit0) {
        this.advanceTimeTo(this.time + timeUnit0.toNanos(v), TimeUnit.NANOSECONDS);
    }

    public void advanceTimeTo(long v, TimeUnit timeUnit0) {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
    }

    @Override  // io.reactivex.Scheduler
    public long now(TimeUnit timeUnit0) {
    }

    private void triggerActions(long v) {
        while(true) {
        label_0:
            TimedRunnable testScheduler$TimedRunnable0 = (TimedRunnable)this.queue.peek();
            if(testScheduler$TimedRunnable0 == null || testScheduler$TimedRunnable0.time > v) {
                break;
            }
            this.time = testScheduler$TimedRunnable0.time == 0L ? this.time : testScheduler$TimedRunnable0.time;
            this.queue.remove(testScheduler$TimedRunnable0);
            if(testScheduler$TimedRunnable0.npO.disposed) {
                goto label_0;
            }
            testScheduler$TimedRunnable0.run.run();
        }
        this.time = v;
    }

    public void triggerActions() {
    }
}

