package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport.WorkerCallback;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelRunOn extends ParallelFlowable {
    static abstract class BaseRunOnSubscriber extends AtomicInteger implements FlowableSubscriber, Runnable, Subscription {
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        Throwable error;
        final int limit;
        final int prefetch;
        final SpscArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;
        final Worker worker;

        BaseRunOnSubscriber(int v, SpscArrayQueue spscArrayQueue0, Worker scheduler$Worker0) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public final void onNext(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void request(long v) {
        }

        final void schedule() {
        }
    }

    final class MultiWorkerCallback implements WorkerCallback {
        final Subscriber[] nmV;
        final ParallelRunOn nmW;
        final Subscriber[] subscribers;

        MultiWorkerCallback(ParallelRunOn parallelRunOn0, Subscriber[] arr_subscriber, Subscriber[] arr_subscriber1) {
        }

        @Override  // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport$WorkerCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Worker scheduler$Worker0) {
            this.nmW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.subscribers, this.nmV, scheduler$Worker0);
        }
    }

    static final class RunOnConditionalSubscriber extends BaseRunOnSubscriber {
        final ConditionalSubscriber downstream;
        private static final long serialVersionUID;

        RunOnConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, int v, SpscArrayQueue spscArrayQueue0, Worker scheduler$Worker0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
                subscription0.request(((long)this.prefetch));
            }
        }

        @Override
        public void run() {
        }
    }

    static final class RunOnSubscriber extends BaseRunOnSubscriber {
        final Subscriber downstream;
        private static final long serialVersionUID;

        RunOnSubscriber(Subscriber subscriber0, int v, SpscArrayQueue spscArrayQueue0, Worker scheduler$Worker0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override
        public void run() {
        }
    }

    final ParallelFlowable nmN;
    final int prefetch;
    final Scheduler scheduler;

    public ParallelRunOn(ParallelFlowable parallelFlowable0, Scheduler scheduler0, int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Subscriber[] arr_subscriber, Subscriber[] arr_subscriber1, Worker scheduler$Worker0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

