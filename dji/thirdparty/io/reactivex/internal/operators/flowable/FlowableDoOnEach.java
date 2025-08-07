package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableDoOnEach extends AbstractFlowableWithUpstream {
    static final class DoOnEachConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final Action onAfterTerminate;
        final Action onComplete;
        final Consumer onError;
        final Consumer onNext;

        DoOnEachConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class DoOnEachSubscriber extends BasicFuseableSubscriber {
        final Action onAfterTerminate;
        final Action onComplete;
        final Consumer onError;
        final Consumer onNext;

        DoOnEachSubscriber(Subscriber subscriber0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
            super(subscriber0);
            this.onNext = consumer0;
            this.onError = consumer1;
            this.onComplete = action0;
            this.onAfterTerminate = action1;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Action onAfterTerminate;
    final Action onComplete;
    final Consumer onError;
    final Consumer onNext;

    public FlowableDoOnEach(Publisher publisher0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

