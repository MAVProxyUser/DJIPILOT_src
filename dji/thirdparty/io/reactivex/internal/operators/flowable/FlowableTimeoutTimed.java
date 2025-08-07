package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.FullArbiter;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableTimeoutTimed extends AbstractFlowableWithUpstream {
    static final class TimeoutTimedOtherSubscriber implements Disposable, Subscriber {
        final Subscriber actual;
        final FullArbiter arbiter;
        volatile boolean done;
        volatile long index;
        final Publisher other;
        Subscription s;
        final long timeout;
        final AtomicReference timer;
        final TimeUnit unit;
        final Worker worker;

        TimeoutTimedOtherSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, Publisher publisher0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.worker.dispose();
            DisposableHelper.dispose(this.timer);
            this.arbiter.onError(throwable0, this.s);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        void scheduleTimeout(long v) {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutTimedOtherSubscriber.1 implements Runnable {
                final long val$idx;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutTimedOtherSubscriber.1(TimeoutTimedOtherSubscriber flowableTimeoutTimed$TimeoutTimedOtherSubscriber0, long v) {
                }

                @Override
                public void run() {
                }
            }

        }

        void subscribeNext() {
        }
    }

    static final class TimeoutTimedSubscriber implements Disposable, Subscriber, Subscription {
        final Subscriber actual;
        volatile boolean done;
        volatile long index;
        Subscription s;
        final long timeout;
        final AtomicReference timer;
        final TimeUnit unit;
        final Worker worker;

        TimeoutTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.worker.isDisposed();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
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
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                this.actual.onSubscribe(this);
                this.scheduleTimeout(0L);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        void scheduleTimeout(long v) {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutTimedSubscriber.1 implements Runnable {
                final long val$idx;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutTimedSubscriber.1(long v) {
                    TimeoutTimedSubscriber.this = flowableTimeoutTimed$TimeoutTimedSubscriber0;
                    this.val$idx = v;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }
    }

    static final Disposable NEW_TIMER;
    final Publisher other;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    static {
    }

    public FlowableTimeoutTimed(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0, Publisher publisher1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }

    final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.1 implements Disposable {
        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

}

