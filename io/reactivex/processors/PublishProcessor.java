package io.reactivex.processors;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class PublishProcessor extends FlowableProcessor {
    static final class PublishSubscription extends AtomicLong implements Subscription {
        final Subscriber downstream;
        final PublishProcessor parent;
        private static final long serialVersionUID;

        PublishSubscription(Subscriber subscriber0, PublishProcessor publishProcessor0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        public boolean isCancelled() {
        }

        boolean isFull() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
            if(this.get() != 0x8000000000000000L) {
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        public void onNext(Object object0) {
            long v = this.get();
            if(v == 0x8000000000000000L) {
                return;
            }
            if(v != 0L) {
                this.downstream.onNext(object0);
                BackpressureHelper.producedCancel(this, 1L);
                return;
            }
            this.cancel();
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not emit value due to lack of requests");
            this.downstream.onError(missingBackpressureException0);
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    Throwable error;
    static final PublishSubscription[] npu;
    static final PublishSubscription[] npv;
    final AtomicReference subscribers;

    static {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PublishSubscription publishProcessor$PublishSubscription0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PublishSubscription publishProcessor$PublishSubscription0) {
    }

    public static PublishProcessor ekE() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
    }

    public boolean offer(Object object0) {
        if(object0 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        PublishSubscription[] arr_publishProcessor$PublishSubscription = (PublishSubscription[])this.subscribers.get();
        for(int v1 = 0; v1 < arr_publishProcessor$PublishSubscription.length; ++v1) {
            if(arr_publishProcessor$PublishSubscription[v1].isFull()) {
                return false;
            }
        }
        for(int v = 0; v < arr_publishProcessor$PublishSubscription.length; ++v) {
            arr_publishProcessor$PublishSubscription[v].onNext(object0);
        }
        return true;
    }

    @Override  // org.reactivestreams.Subscriber
    public void onComplete() {
        Object object0 = this.subscribers.get();
        PublishSubscription[] arr_publishProcessor$PublishSubscription = PublishProcessor.npu;
        if(object0 == arr_publishProcessor$PublishSubscription) {
            return;
        }
        PublishSubscription[] arr_publishProcessor$PublishSubscription1 = (PublishSubscription[])this.subscribers.getAndSet(arr_publishProcessor$PublishSubscription);
        for(int v = 0; v < arr_publishProcessor$PublishSubscription1.length; ++v) {
            arr_publishProcessor$PublishSubscription1[v].onComplete();
        }
    }

    @Override  // org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
        ObjectHelper.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        Object object0 = this.subscribers.get();
        PublishSubscription[] arr_publishProcessor$PublishSubscription = PublishProcessor.npu;
        if(object0 == arr_publishProcessor$PublishSubscription) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        this.error = throwable0;
        PublishSubscription[] arr_publishProcessor$PublishSubscription1 = (PublishSubscription[])this.subscribers.getAndSet(arr_publishProcessor$PublishSubscription);
        for(int v = 0; v < arr_publishProcessor$PublishSubscription1.length; ++v) {
            arr_publishProcessor$PublishSubscription1[v].onError(throwable0);
        }
    }

    @Override  // org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }
}

