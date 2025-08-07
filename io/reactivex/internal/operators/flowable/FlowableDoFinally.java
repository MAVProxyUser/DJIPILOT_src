package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableDoFinally extends AbstractFlowableWithUpstream {
    static final class DoFinallyConditionalSubscriber extends BasicIntQueueSubscription implements ConditionalSubscriber {
        final ConditionalSubscriber downstream;
        final Action onFinally;
        QueueSubscription qs;
        private static final long serialVersionUID;
        boolean syncFused;
        Subscription upstream;

        DoFinallyConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Action action0) {
            this.downstream = conditionalSubscriber0;
            this.onFinally = action0;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void eiP() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            Object object0 = this.qs.poll();
            if(object0 == null && (this.syncFused)) {
                this.eiP();
            }
            return object0;
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class DoFinallySubscriber extends BasicIntQueueSubscription implements FlowableSubscriber {
        final Subscriber downstream;
        final Action onFinally;
        QueueSubscription qs;
        private static final long serialVersionUID;
        boolean syncFused;
        Subscription upstream;

        DoFinallySubscriber(Subscriber subscriber0, Action action0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void eiP() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
            this.eiP();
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            Object object0 = this.qs.poll();
            if(object0 == null && (this.syncFused)) {
                this.eiP();
            }
            return object0;
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Action onFinally;

    public FlowableDoFinally(Flowable flowable0, Action action0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

