package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subscriptions.BooleanSubscription;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

public class TestScheduler extends Scheduler {
    static class CompareActionsByTime implements Comparator {
        public int compare(TimedAction testScheduler$TimedAction0, TimedAction testScheduler$TimedAction1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    final class InnerTestScheduler extends Worker {
        private final BooleanSubscription s;

        InnerTestScheduler(TestScheduler testScheduler0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public long now() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00) {

            class dji.thirdparty.rx.schedulers.TestScheduler.InnerTestScheduler.2 implements Action0 {
                final TimedAction val$timedAction;

                dji.thirdparty.rx.schedulers.TestScheduler.InnerTestScheduler.2(TimedAction testScheduler$TimedAction0) {
                    InnerTestScheduler.this = testScheduler$InnerTestScheduler0;
                    this.val$timedAction = testScheduler$TimedAction0;
                    super();
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {

            class dji.thirdparty.rx.schedulers.TestScheduler.InnerTestScheduler.1 implements Action0 {
                final TimedAction val$timedAction;

                dji.thirdparty.rx.schedulers.TestScheduler.InnerTestScheduler.1(InnerTestScheduler testScheduler$InnerTestScheduler0, TimedAction testScheduler$TimedAction0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
            this.s.unsubscribe();
        }
    }

    static final class TimedAction {
        final Action0 action;
        private final long count;
        final Worker scheduler;
        final long time;

        TimedAction(Worker scheduler$Worker0, long v, Action0 action00) {
        }

        static long access$000(TimedAction testScheduler$TimedAction0) {
            return testScheduler$TimedAction0.count;
        }

        @Override
        public String toString() {
            return String.format("TimedAction(time = %d, action = %s)", ((long)this.time), this.action.toString());
        }
    }

    static long counter;
    final Queue queue;
    long time;

    static {
    }

    public TestScheduler() {
        this.queue = new PriorityQueue(11, new CompareActionsByTime());
    }

    public void advanceTimeBy(long v, TimeUnit timeUnit0) {
    }

    public void advanceTimeTo(long v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
        return new InnerTestScheduler(this);
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public long now() {
        return TimeUnit.NANOSECONDS.toMillis(this.time);
    }

    private void triggerActions(long v) {
        while(!this.queue.isEmpty()) {
            TimedAction testScheduler$TimedAction0 = (TimedAction)this.queue.peek();
            if(testScheduler$TimedAction0.time > v) {
                break;
            }
            this.time = testScheduler$TimedAction0.time == 0L ? this.time : testScheduler$TimedAction0.time;
            this.queue.remove();
            if(testScheduler$TimedAction0.scheduler.isUnsubscribed()) {
                continue;
            }
            testScheduler$TimedAction0.action.call();
        }
        this.time = v;
    }

    public void triggerActions() {
    }
}

