package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSamplePublisher extends Flowable {
    static final class SampleMainEmitLast extends SamplePublisherSubscriber {
        volatile boolean done;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        SampleMainEmitLast(Subscriber subscriber0, Publisher publisher0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
        void ejd() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
        void eje() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
        void run() {
        }
    }

    static final class SampleMainNoLast extends SamplePublisherSubscriber {
        private static final long serialVersionUID;

        SampleMainNoLast(Subscriber subscriber0, Publisher publisher0) {
            super(subscriber0, publisher0);
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
        void ejd() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
        void eje() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
        void run() {
        }
    }

    static abstract class SamplePublisherSubscriber extends AtomicReference implements FlowableSubscriber, Subscription {
        final Subscriber downstream;
        final AtomicReference other;
        final AtomicLong requested;
        final Publisher sampler;
        private static final long serialVersionUID;
        Subscription upstream;

        SamplePublisherSubscriber(Subscriber subscriber0, Publisher publisher0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this.other);
            this.upstream.cancel();
        }

        public void complete() {
        }

        abstract void ejd();

        abstract void eje();

        void emit() {
        }

        public void error(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            this.ejd();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onError(throwable0);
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

        abstract void run();
    }

    static final class SamplerSubscriber implements FlowableSubscriber {
        final SamplePublisherSubscriber nkk;

        SamplerSubscriber(SamplePublisherSubscriber flowableSamplePublisher$SamplePublisherSubscriber0) {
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
            this.nkk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscription0);
        }
    }

    final boolean emitLast;
    final Publisher other;
    final Publisher source;

    public FlowableSamplePublisher(Publisher publisher0, Publisher publisher1, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

