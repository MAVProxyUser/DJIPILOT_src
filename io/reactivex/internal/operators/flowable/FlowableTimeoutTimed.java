package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTimeoutTimed extends AbstractFlowableWithUpstream {
    static final class FallbackSubscriber implements FlowableSubscriber {
        final Subscriber downstream;
        final SubscriptionArbiter nkn;

        FallbackSubscriber(Subscriber subscriber0, SubscriptionArbiter subscriptionArbiter0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    static final class TimeoutFallbackSubscriber extends SubscriptionArbiter implements FlowableSubscriber, TimeoutSupport {
        long consumed;
        final Subscriber downstream;
        Publisher fallback;
        final AtomicLong index;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final long timeout;
        final TimeUnit unit;
        final AtomicReference upstream;
        final Worker worker;

        TimeoutFallbackSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, Publisher publisher0) {
        }

        void aP(long v) {
        }

        @Override  // io.reactivex.internal.subscriptions.SubscriptionArbiter
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
                this.task.dispose();
                this.downstream.onError(throwable0);
                this.worker.dispose();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
        }
    }

    static final class TimeoutSubscriber extends AtomicLong implements FlowableSubscriber, TimeoutSupport, Subscription {
        final Subscriber downstream;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final long timeout;
        final TimeUnit unit;
        final AtomicReference upstream;
        final Worker worker;

        TimeoutSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        void aP(long v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            long v = this.get();
            if(v != 0x7FFFFFFFFFFFFFFFL && (this.compareAndSet(v, 1L + v))) {
                ((Disposable)this.task.get()).dispose();
                this.downstream.onNext(object0);
                this.aP(1L + v);
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    interface TimeoutSupport {
        void onTimeout(long arg1);
    }

    static final class TimeoutTask implements Runnable {
        final long idx;
        final TimeoutSupport nkq;

        TimeoutTask(long v, TimeoutSupport flowableTimeoutTimed$TimeoutSupport0) {
        }

        @Override
        public void run() {
        }
    }

    final Publisher other;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public FlowableTimeoutTimed(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

