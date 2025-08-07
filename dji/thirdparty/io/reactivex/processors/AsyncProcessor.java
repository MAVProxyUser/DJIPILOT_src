package dji.thirdparty.io.reactivex.processors;

import dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class AsyncProcessor extends FlowableProcessor {
    static final class AsyncSubscription extends DeferredScalarSubscription {
        final AsyncProcessor parent;
        private static final long serialVersionUID;

        AsyncSubscription(Subscriber subscriber0, AsyncProcessor asyncProcessor0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        void onComplete() {
        }

        void onError(Throwable throwable0) {
        }
    }

    static final AsyncSubscription[] EMPTY;
    static final AsyncSubscription[] TERMINATED;
    Throwable error;
    final AtomicReference subscribers;
    Object value;

    static {
    }

    AsyncProcessor() {
        this.subscribers = new AtomicReference(AsyncProcessor.EMPTY);
    }

    boolean add(AsyncSubscription asyncProcessor$AsyncSubscription0) {
    }

    public static AsyncProcessor create() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
        return ((AsyncSubscription[])this.subscribers.get()).length != 0;
    }

    @Override  // dji.thirdparty.io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
    }

    void nullOnNext() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
        if(this.subscribers.get() == AsyncProcessor.TERMINATED) {
            subscription0.cancel();
            return;
        }
        subscription0.request(0x7FFFFFFFFFFFFFFFL);
    }

    void remove(AsyncSubscription asyncProcessor$AsyncSubscription0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

