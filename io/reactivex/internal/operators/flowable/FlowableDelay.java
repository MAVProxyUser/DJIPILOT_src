package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableDelay extends AbstractFlowableWithUpstream {
    static final class DelaySubscriber implements FlowableSubscriber, Subscription {
        final class OnComplete implements Runnable {
            final DelaySubscriber njy;

            OnComplete(DelaySubscriber flowableDelay$DelaySubscriber0) {
            }

            @Override
            public void run() {
            }
        }

        final class OnError implements Runnable {
            final DelaySubscriber njy;
            private final Throwable njz;

            OnError(DelaySubscriber flowableDelay$DelaySubscriber0, Throwable throwable0) {
            }

            @Override
            public void run() {
            }
        }

        final class OnNext implements Runnable {
            final DelaySubscriber njy;
            private final Object t;

            OnNext(DelaySubscriber flowableDelay$DelaySubscriber0, Object object0) {
            }

            @Override
            public void run() {
                this.njy.downstream.onNext(this.t);
            }
        }

        final long delay;
        final boolean delayError;
        final Subscriber downstream;
        final Worker nhP;
        final TimeUnit unit;
        Subscription upstream;

        DelaySubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, boolean z) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            this.nhP.dispose();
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
    }

    final long delay;
    final boolean delayError;
    final Scheduler scheduler;
    final TimeUnit unit;

    public FlowableDelay(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

