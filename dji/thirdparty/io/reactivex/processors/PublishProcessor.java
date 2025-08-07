package dji.thirdparty.io.reactivex.processors;

import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class PublishProcessor extends FlowableProcessor {
    static final class PublishSubscription extends AtomicLong implements Subscription {
        final Subscriber actual;
        final PublishProcessor parent;
        private static final long serialVersionUID;

        PublishSubscription(Subscriber subscriber0, PublishProcessor publishProcessor0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        public boolean isCancelled() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final PublishSubscription[] EMPTY;
    static final PublishSubscription[] TERMINATED;
    Throwable error;
    final AtomicReference subscribers;

    static {
        PublishProcessor.TERMINATED = new PublishSubscription[0];
        PublishProcessor.EMPTY = new PublishSubscription[0];
    }

    boolean add(PublishSubscription publishProcessor$PublishSubscription0) {
    }

    public static PublishProcessor create() {
        return new PublishProcessor();
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
        if(this.subscribers.get() == PublishProcessor.TERMINATED) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.error = throwable0;
        PublishSubscription[] arr_publishProcessor$PublishSubscription = (PublishSubscription[])this.subscribers.getAndSet(PublishProcessor.TERMINATED);
        for(int v = 0; v < arr_publishProcessor$PublishSubscription.length; ++v) {
            arr_publishProcessor$PublishSubscription[v].onError(throwable0);
        }
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    void remove(PublishSubscription publishProcessor$PublishSubscription0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

