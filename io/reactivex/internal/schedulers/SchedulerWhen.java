package io.reactivex.internal.schedulers;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.processors.FlowableProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class SchedulerWhen extends Scheduler implements Disposable {
    static final class CreateWorkerFunction implements Function {
        final class WorkerCompletable extends Completable {
            final ScheduledAction nop;
            final CreateWorkerFunction noq;

            WorkerCompletable(ScheduledAction schedulerWhen$ScheduledAction0) {
                this.nop = schedulerWhen$ScheduledAction0;
            }

            @Override  // io.reactivex.Completable
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
            }
        }

        final Worker noo;

        CreateWorkerFunction(Worker scheduler$Worker0) {
        }

        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScheduledAction schedulerWhen$ScheduledAction0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static class DelayedAction extends ScheduledAction {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        DelayedAction(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }

        @Override  // io.reactivex.internal.schedulers.SchedulerWhen$ScheduledAction
        protected Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Worker scheduler$Worker0, CompletableObserver completableObserver0) {
        }
    }

    static class ImmediateAction extends ScheduledAction {
        private final Runnable action;

        ImmediateAction(Runnable runnable0) {
        }

        @Override  // io.reactivex.internal.schedulers.SchedulerWhen$ScheduledAction
        protected Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Worker scheduler$Worker0, CompletableObserver completableObserver0) {
        }
    }

    static class OnCompletedAction implements Runnable {
        final Runnable action;
        final CompletableObserver nor;

        OnCompletedAction(Runnable runnable0, CompletableObserver completableObserver0) {
        }

        @Override
        public void run() {
        }
    }

    static final class QueueWorker extends Worker {
        private final Worker noo;
        private final FlowableProcessor nos;
        private final AtomicBoolean unsubscribed;

        QueueWorker(FlowableProcessor flowableProcessor0, Worker scheduler$Worker0) {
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
    }

    static abstract class ScheduledAction extends AtomicReference implements Disposable {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Worker scheduler$Worker0, CompletableObserver completableObserver0) {
        }

        protected abstract Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Worker arg1, CompletableObserver arg2);

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return ((Disposable)this.get()).isDisposed();
        }
    }

    static final class SubscribedDisposable implements Disposable {
        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    private Disposable disposable;
    static final Disposable nnR;
    private final Scheduler nol;
    private final FlowableProcessor nom;
    static final Disposable non;

    static {
    }

    public SchedulerWhen(Function function0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.Scheduler
    public Worker eil() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }
}

