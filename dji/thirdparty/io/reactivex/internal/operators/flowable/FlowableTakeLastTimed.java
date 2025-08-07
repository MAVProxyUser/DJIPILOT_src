package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableTakeLastTimed extends AbstractFlowableWithUpstream {
    static final class TakeLastTimedSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        final long count;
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

        TakeLastTimedSubscriber(Subscriber subscriber0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminated(boolean z, Subscriber subscriber0, boolean z1) {
            if(this.cancelled) {
                this.queue.clear();
                return true;
            }
            if(!z1) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    this.queue.clear();
                    subscriber0.onError(throwable1);
                    return true;
                }
                if(z) {
                    subscriber0.onComplete();
                    return true;
                }
            }
            else if(z) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    subscriber0.onError(throwable0);
                    return true;
                }
                subscriber0.onComplete();
                return true;
            }
            return false;
        }

        void drain() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.delayError) {
                this.trim(this.scheduler.now(this.unit), this.queue);
            }
            this.error = throwable0;
            this.done = true;
            this.drain();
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

        void trim(long v, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }
    }

    final int bufferSize;
    final long count;
    final boolean delayError;
    final Scheduler scheduler;
    final long time;
    final TimeUnit unit;

    public FlowableTakeLastTimed(Publisher publisher0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2, boolean z) {
        super(publisher0);
        this.count = v;
        this.time = v1;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.bufferSize = v2;
        this.delayError = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

