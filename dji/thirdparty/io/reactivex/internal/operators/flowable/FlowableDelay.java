package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;

public final class FlowableDelay extends AbstractFlowableWithUpstream {
    static final class DelaySubscriber implements Subscriber, Subscription {
        final Subscriber actual;
        final long delay;
        final boolean delayError;
        Subscription s;
        final TimeUnit unit;
        final Worker w;

        DelaySubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelay.DelaySubscriber.3 implements Runnable {
                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelay.DelaySubscriber.3(DelaySubscriber flowableDelay$DelaySubscriber0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelay.DelaySubscriber.2 implements Runnable {
                final Throwable val$t;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelay.DelaySubscriber.2(DelaySubscriber flowableDelay$DelaySubscriber0, Throwable throwable0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelay.DelaySubscriber.1 implements Runnable {
                final Object val$t;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelay.DelaySubscriber.1(DelaySubscriber flowableDelay$DelaySubscriber0, Object object0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final long delay;
    final boolean delayError;
    final Scheduler scheduler;
    final TimeUnit unit;

    public FlowableDelay(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
        super(publisher0);
        this.delay = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.delayError = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

