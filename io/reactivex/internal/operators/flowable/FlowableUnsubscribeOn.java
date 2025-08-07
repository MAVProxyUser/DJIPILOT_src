package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableUnsubscribeOn extends AbstractFlowableWithUpstream {
    static final class UnsubscribeSubscriber extends AtomicBoolean implements FlowableSubscriber, Subscription {
        final class Cancellation implements Runnable {
            final UnsubscribeSubscriber nkr;

            Cancellation(UnsubscribeSubscriber flowableUnsubscribeOn$UnsubscribeSubscriber0) {
            }

            @Override
            public void run() {
                this.nkr.upstream.cancel();
            }
        }

        final Subscriber downstream;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        Subscription upstream;

        UnsubscribeSubscriber(Subscriber subscriber0, Scheduler scheduler0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(this.compareAndSet(false, true)) {
                Cancellation flowableUnsubscribeOn$UnsubscribeSubscriber$Cancellation0 = new Cancellation(this);
                this.scheduler.Wwwwwwwwwwwwww(flowableUnsubscribeOn$UnsubscribeSubscriber$Cancellation0);
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(!this.get()) {
                this.downstream.onNext(object0);
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            this.upstream.request(v);
        }
    }

    final Scheduler scheduler;

    public FlowableUnsubscribeOn(Flowable flowable0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

