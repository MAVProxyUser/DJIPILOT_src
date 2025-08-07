package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableSubscribeOn extends AbstractFlowableWithUpstream {
    static final class SubscribeOnSubscriber extends AtomicReference implements Subscriber, Subscription, Runnable {
        final Subscriber actual;
        final boolean nonScheduledRequests;
        final AtomicLong requested;
        final AtomicReference s;
        private static final long serialVersionUID;
        Publisher source;
        final Worker worker;

        SubscribeOnSubscriber(Subscriber subscriber0, Worker scheduler$Worker0, Publisher publisher0, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.actual.onNext(object0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        void requestUpstream(long v, Subscription subscription0) {
            if(!this.nonScheduledRequests && Thread.currentThread() != this.get()) {
                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSubscribeOn.SubscribeOnSubscriber.1 flowableSubscribeOn$SubscribeOnSubscriber$10 = new Runnable(subscription0, v) {
                    final long val$n;
                    final Subscription val$s;

                    @Override
                    public void run() {
                    }
                };
                this.worker.schedule(flowableSubscribeOn$SubscribeOnSubscriber$10);
                return;
            }
            subscription0.request(v);
        }

        @Override
        public void run() {
            this.lazySet(Thread.currentThread());
            Publisher publisher0 = this.source;
            this.source = null;
            publisher0.subscribe(this);
        }
    }

    final boolean nonScheduledRequests;
    final Scheduler scheduler;

    public FlowableSubscribeOn(Publisher publisher0, Scheduler scheduler0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

