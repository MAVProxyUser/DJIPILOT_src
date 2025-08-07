package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWindowTimed extends AbstractFlowableWithUpstream {
    static final class WindowExactBoundedSubscriber extends QueueDrainSubscriber implements Subscription {
        static final class ConsumerIndexHolder implements Runnable {
            final long index;
            final WindowExactBoundedSubscriber nkC;

            ConsumerIndexHolder(long v, WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber0) {
            }

            @Override
            public void run() {
                WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber0 = this.nkC;
                if(WindowExactBoundedSubscriber.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableWindowTimed$WindowExactBoundedSubscriber0)) {
                    flowableWindowTimed$WindowExactBoundedSubscriber0.terminated = true;
                    flowableWindowTimed$WindowExactBoundedSubscriber0.dispose();
                }
                else {
                    WindowExactBoundedSubscriber.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableWindowTimed$WindowExactBoundedSubscriber0).offer(this);
                }
                if(flowableWindowTimed$WindowExactBoundedSubscriber0.enter()) {
                    flowableWindowTimed$WindowExactBoundedSubscriber0.drainLoop();
                }
            }
        }

        final int bufferSize;
        long count;
        final long maxSize;
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        final Scheduler scheduler;
        volatile boolean terminated;
        final SequentialDisposable timer;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;
        UnicastProcessor window;
        final Worker worker;

        WindowExactBoundedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, long v2, boolean z) {
        }

        static SimplePlainQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        public void dispose() {
        }

        void drainLoop() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                Subscriber subscriber0 = this.downstream;
                subscriber0.onSubscribe(this);
                if(this.cancelled) {
                    return;
                }
                UnicastProcessor unicastProcessor0 = UnicastProcessor.WC(this.bufferSize);
                this.window = unicastProcessor0;
                long v = this.requested();
                if(v == 0L) {
                    this.cancelled = true;
                    subscription0.cancel();
                    subscriber0.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                }
                else {
                    subscriber0.onNext(unicastProcessor0);
                    if(v != 0x7FFFFFFFFFFFFFFFL) {
                        this.produced(1L);
                    }
                    ConsumerIndexHolder flowableWindowTimed$WindowExactBoundedSubscriber$ConsumerIndexHolder0 = new ConsumerIndexHolder(this.producerIndex, this);
                    Disposable disposable0 = this.restartTimerOnMaxSize ? this.worker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableWindowTimed$WindowExactBoundedSubscriber$ConsumerIndexHolder0, this.timespan, this.timespan, this.unit) : this.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableWindowTimed$WindowExactBoundedSubscriber$ConsumerIndexHolder0, this.timespan, this.timespan, this.unit);
                    if(this.timer.replace(disposable0)) {
                        subscription0.request(0x7FFFFFFFFFFFFFFFL);
                        return;
                    }
                }
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class WindowExactUnboundedSubscriber extends QueueDrainSubscriber implements FlowableSubscriber, Runnable, Subscription {
        static final Object NEXT;
        final int bufferSize;
        final Scheduler scheduler;
        volatile boolean terminated;
        final SequentialDisposable timer;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;
        UnicastProcessor window;

        static {
        }

        WindowExactUnboundedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
            super(subscriber0, new MpscLinkedQueue());
            this.timer = new SequentialDisposable();
            this.timespan = v;
            this.unit = timeUnit0;
            this.scheduler = scheduler0;
            this.bufferSize = v1;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        public void dispose() {
            DisposableHelper.dispose(this.timer);
        }

        void drainLoop() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            if(this.enter()) {
                this.drainLoop();
            }
            this.downstream.onComplete();
            this.dispose();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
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

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
        }
    }

    static final class WindowSkipSubscriber extends QueueDrainSubscriber implements Runnable, Subscription {
        final class Completion implements Runnable {
            private final UnicastProcessor nkD;
            final WindowSkipSubscriber nkE;

            Completion(WindowSkipSubscriber flowableWindowTimed$WindowSkipSubscriber0, UnicastProcessor unicastProcessor0) {
            }

            @Override
            public void run() {
            }
        }

        static final class SubjectWork {
            final UnicastProcessor nky;
            final boolean open;

            SubjectWork(UnicastProcessor unicastProcessor0, boolean z) {
            }
        }

        final int bufferSize;
        volatile boolean terminated;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;
        final List windows;
        final Worker worker;

        WindowSkipSubscriber(Subscriber subscriber0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0, int v2) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnicastProcessor unicastProcessor0) {
            this.queue.offer(new SubjectWork(unicastProcessor0, false));
            if(this.enter()) {
                this.drainLoop();
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        public void dispose() {
            this.worker.dispose();
        }

        void drainLoop() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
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

    public FlowableWindowTimed(Flowable flowable0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, long v2, int v3, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

