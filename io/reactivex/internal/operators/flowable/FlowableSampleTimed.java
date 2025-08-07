package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSampleTimed extends AbstractFlowableWithUpstream {
    static final class SampleTimedEmitLast extends SampleTimedSubscriber {
        private static final long serialVersionUID;
        final AtomicInteger wip;

        SampleTimedEmitLast(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedSubscriber
        void complete() {
            this.emit();
            if(this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }

        @Override
        public void run() {
        }
    }

    static final class SampleTimedNoLast extends SampleTimedSubscriber {
        private static final long serialVersionUID;

        SampleTimedNoLast(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedSubscriber
        void complete() {
        }

        @Override
        public void run() {
        }
    }

    static abstract class SampleTimedSubscriber extends AtomicReference implements FlowableSubscriber, Runnable, Subscription {
        final Subscriber downstream;
        final long period;
        final AtomicLong requested;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final SequentialDisposable timer;
        final TimeUnit unit;
        Subscription upstream;

        SampleTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        abstract void complete();

        void emit() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.cancelTimer();
            this.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.lazySet(object0);
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final boolean emitLast;
    final long period;
    final Scheduler scheduler;
    final TimeUnit unit;

    public FlowableSampleTimed(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

