package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

public final class FlowableDoOnEach extends AbstractFlowableWithUpstream {
    static final class DoOnEachConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final Action niT;
        final Action onComplete;
        final Consumer onError;
        final Consumer onNext;

        DoOnEachConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
            super(conditionalSubscriber0);
            this.onNext = consumer0;
            this.onError = consumer1;
            this.onComplete = action0;
            this.niT = action1;
        }

        @Override  // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            return this.transitiveBoundaryFusion(v);
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class DoOnEachSubscriber extends BasicFuseableSubscriber {
        final Action niT;
        final Action onComplete;
        final Consumer onError;
        final Consumer onNext;

        DoOnEachSubscriber(Subscriber subscriber0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
        }

        @Override  // io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Action niT;
    final Action onComplete;
    final Consumer onError;
    final Consumer onNext;

    public FlowableDoOnEach(Flowable flowable0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
        super(flowable0);
        this.onNext = consumer0;
        this.onError = consumer1;
        this.onComplete = action0;
        this.niT = action1;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        if((subscriber0 instanceof ConditionalSubscriber)) {
            this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DoOnEachConditionalSubscriber(((ConditionalSubscriber)subscriber0), this.onNext, this.onError, this.onComplete, this.niT));
            return;
        }
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DoOnEachSubscriber(subscriber0, this.onNext, this.onError, this.onComplete, this.niT));
    }
}

