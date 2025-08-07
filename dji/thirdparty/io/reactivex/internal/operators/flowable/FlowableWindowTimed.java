package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber;
import dji.thirdparty.io.reactivex.processors.UnicastProcessor;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class FlowableWindowTimed extends AbstractFlowableWithUpstream {
    static final class WindowExactBoundedSubscriber extends QueueDrainSubscriber implements Subscription {
        static final class ConsumerIndexHolder implements Runnable {
            final long index;
            final WindowExactBoundedSubscriber parent;

            ConsumerIndexHolder(long v, WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber0) {
                this.index = v;
                this.parent = flowableWindowTimed$WindowExactBoundedSubscriber0;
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
        Subscription s;
        final Scheduler scheduler;
        volatile boolean terminated;
        final SequentialDisposable timer;
        final long timespan;
        final TimeUnit unit;
        UnicastProcessor window;
        Worker worker;

        WindowExactBoundedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, long v2, boolean z) {
        }

        static boolean access$000(WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber0) {
            return flowableWindowTimed$WindowExactBoundedSubscriber0.cancelled;
        }

        static SimplePlainQueue access$100(WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        public void dispose() {
        }

        void drainLoop() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            if(this.enter()) {
                this.drainLoop();
            }
            this.dispose();
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            this.requested(v);
        }
    }

    static final class WindowExactUnboundedSubscriber extends QueueDrainSubscriber implements Subscriber, Subscription, Runnable {
        static final Object NEXT;
        final int bufferSize;
        Subscription s;
        final Scheduler scheduler;
        volatile boolean terminated;
        final SequentialDisposable timer;
        final long timespan;
        final TimeUnit unit;
        UnicastProcessor window;

        static {
            WindowExactUnboundedSubscriber.NEXT = new Object();
        }

        WindowExactUnboundedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        public void dispose() {
        }

        void drainLoop() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            this.done = true;
            if(this.enter()) {
                this.drainLoop();
            }
            this.dispose();
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
        }
    }

    static final class WindowSkipSubscriber extends QueueDrainSubscriber implements Subscription, Runnable {
        static final class SubjectWork {
            final boolean open;
            final UnicastProcessor w;

            SubjectWork(UnicastProcessor unicastProcessor0, boolean z) {
            }
        }

        final int bufferSize;
        Subscription s;
        volatile boolean terminated;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        final List windows;
        final Worker worker;

        WindowSkipSubscriber(Subscriber subscriber0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0, int v2) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void complete(UnicastProcessor unicastProcessor0) {
        }

        public void dispose() {
        }

        void drainLoop() {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowSkipSubscriber.2 implements Runnable {
                final UnicastProcessor val$w;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowSkipSubscriber.2(WindowSkipSubscriber flowableWindowTimed$WindowSkipSubscriber0, UnicastProcessor unicastProcessor0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            if(this.enter()) {
                this.drainLoop();
            }
            this.dispose();
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.fastEnter()) {
                for(Object object1: this.windows) {
                    ((UnicastProcessor)object1).onNext(object0);
                }
                if(this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                this.queue.offer(object0);
                if(!this.enter()) {
                    return;
                }
            }
            this.drainLoop();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowSkipSubscriber.1 implements Runnable {
                final UnicastProcessor val$w;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowSkipSubscriber.1(WindowSkipSubscriber flowableWindowTimed$WindowSkipSubscriber0, UnicastProcessor unicastProcessor0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            this.requested(v);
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

    public FlowableWindowTimed(Publisher publisher0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, long v2, int v3, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

