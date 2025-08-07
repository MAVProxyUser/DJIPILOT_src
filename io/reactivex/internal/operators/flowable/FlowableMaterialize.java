package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Notification;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import org.reactivestreams.Subscriber;

public final class FlowableMaterialize extends AbstractFlowableWithUpstream {
    static final class MaterializeSubscriber extends SinglePostCompleteSubscriber {
        private static final long serialVersionUID;

        MaterializeSubscriber(Subscriber subscriber0) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        public void onDrop(Object object0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    public FlowableMaterialize(Flowable flowable0) {
        super(flowable0);
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

