package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableMaterialize extends AbstractFlowableWithUpstream {
    static final class MaterializeSubscriber extends SinglePostCompleteSubscriber {
        private static final long serialVersionUID;

        MaterializeSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        protected void onDrop(Notification notification0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        public void onDrop(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.complete(Notification.createOnError(throwable0));
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            ++this.produced;
            this.actual.onNext(Notification.createOnNext(object0));
        }
    }

    public FlowableMaterialize(Publisher publisher0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        this.source.subscribe(new MaterializeSubscriber(subscriber0));
    }
}

