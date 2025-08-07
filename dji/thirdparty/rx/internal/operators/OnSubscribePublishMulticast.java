package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class OnSubscribePublishMulticast extends AtomicInteger implements OnSubscribe, Observer, Subscription {
    static final class ParentSubscriber extends Subscriber {
        final OnSubscribePublishMulticast state;

        public ParentSubscriber(OnSubscribePublishMulticast onSubscribePublishMulticast0) {
            this.state = onSubscribePublishMulticast0;
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }
    }

    static final class PublishProducer extends AtomicLong implements Producer, Subscription {
        final Subscriber actual;
        final AtomicBoolean once;
        final OnSubscribePublishMulticast parent;
        private static final long serialVersionUID;

        public PublishProducer(Subscriber subscriber0, OnSubscribePublishMulticast onSubscribePublishMulticast0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final PublishProducer[] EMPTY;
    static final PublishProducer[] TERMINATED;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final ParentSubscriber parent;
    final int prefetch;
    volatile Producer producer;
    final Queue queue;
    private static final long serialVersionUID;
    volatile PublishProducer[] subscribers;

    static {
    }

    public OnSubscribePublishMulticast(int v, boolean z) {
    }

    boolean add(PublishProducer onSubscribePublishMulticast$PublishProducer0) {
    }

    public void call(Subscriber subscriber0) {
        PublishProducer onSubscribePublishMulticast$PublishProducer0 = new PublishProducer(subscriber0, this);
        subscriber0.add(onSubscribePublishMulticast$PublishProducer0);
        subscriber0.setProducer(onSubscribePublishMulticast$PublishProducer0);
        if(this.add(onSubscribePublishMulticast$PublishProducer0)) {
            if(onSubscribePublishMulticast$PublishProducer0.isUnsubscribed()) {
                this.remove(onSubscribePublishMulticast$PublishProducer0);
                return;
            }
            this.drain();
            return;
        }
        Throwable throwable0 = this.error;
        if(throwable0 != null) {
            subscriber0.onError(throwable0);
            return;
        }
        subscriber0.onCompleted();
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    boolean checkTerminated(boolean z, boolean z1) {
    }

    void drain() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
        this.done = true;
        this.drain();
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }

    void remove(PublishProducer onSubscribePublishMulticast$PublishProducer0) {
    }

    void setProducer(Producer producer0) {
    }

    public Subscriber subscriber() {
        return this.parent;
    }

    PublishProducer[] terminate() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }
}

