package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.thirdparty.rx.subscriptions.MultipleAssignmentSubscription;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

final class ExecutorScheduler extends Scheduler {
    static final class ExecutorSchedulerWorker extends Worker implements Runnable {
        final Executor executor;
        final ConcurrentLinkedQueue queue;
        final ScheduledExecutorService service;
        final CompositeSubscription tasks;
        final AtomicInteger wip;

        public ExecutorSchedulerWorker(Executor executor0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override
        public void run() {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00) {
        }

        @Override  // dji.thirdparty.rx.Scheduler$Worker
        public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {

            class dji.thirdparty.rx.schedulers.ExecutorScheduler.ExecutorSchedulerWorker.1 implements Action0 {
                final MultipleAssignmentSubscription val$mas;

                dji.thirdparty.rx.schedulers.ExecutorScheduler.ExecutorSchedulerWorker.1(ExecutorSchedulerWorker executorScheduler$ExecutorSchedulerWorker0, MultipleAssignmentSubscription multipleAssignmentSubscription0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }


            class dji.thirdparty.rx.schedulers.ExecutorScheduler.ExecutorSchedulerWorker.2 implements Action0 {
                final Action0 val$action;
                final MultipleAssignmentSubscription val$mas;
                final Subscription val$removeMas;

                dji.thirdparty.rx.schedulers.ExecutorScheduler.ExecutorSchedulerWorker.2(ExecutorSchedulerWorker executorScheduler$ExecutorSchedulerWorker0, MultipleAssignmentSubscription multipleAssignmentSubscription0, Action0 action00, Subscription subscription0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
            this.tasks.unsubscribe();
            this.queue.clear();
        }
    }

    final Executor executor;

    public ExecutorScheduler(Executor executor0) {
    }

    @Override  // dji.thirdparty.rx.Scheduler
    public Worker createWorker() {
    }
}

