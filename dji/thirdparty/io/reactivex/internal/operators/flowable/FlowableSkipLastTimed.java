package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableSkipLastTimed extends AbstractFlowableWithUpstream {
    static final class SkipLastTimedSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        Subscription s;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final long time;
        final TimeUnit unit;

        SkipLastTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, boolean z2) {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            this.drain();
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
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public FlowableSkipLastTimed(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

