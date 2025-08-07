package io.reactivex.processors;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class AsyncProcessor extends FlowableProcessor {
    static final class AsyncSubscription extends DeferredScalarSubscription {
        final AsyncProcessor parent;
        private static final long serialVersionUID;

        AsyncSubscription(Subscriber subscriber0, AsyncProcessor asyncProcessor0) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        void onComplete() {
        }

        void onError(Throwable throwable0) {
            if(this.isCancelled()) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.downstream.onError(throwable0);
        }
    }

    Throwable error;
    static final AsyncSubscription[] npm;
    static final AsyncSubscription[] npn;
    final AtomicReference subscribers;
    Object value;

    static {
        AsyncProcessor.npm = new AsyncSubscription[0];
        AsyncProcessor.npn = new AsyncSubscription[0];
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AsyncSubscription asyncProcessor$AsyncSubscription0) {
        AsyncSubscription[] arr_asyncProcessor$AsyncSubscription1;
        do {
            AsyncSubscription[] arr_asyncProcessor$AsyncSubscription = (AsyncSubscription[])this.subscribers.get();
            int v = arr_asyncProcessor$AsyncSubscription.length;
            if(v == 0) {
                return;
            }
            int v1 = -1;
            for(int v2 = 0; v2 < v; ++v2) {
                if(arr_asyncProcessor$AsyncSubscription[v2] == asyncProcessor$AsyncSubscription0) {
                    v1 = v2;
                    break;
                }
            }
            if(v1 < 0) {
                return;
            }
            if(v == 1) {
                arr_asyncProcessor$AsyncSubscription1 = AsyncProcessor.npm;
            }
            else {
                AsyncSubscription[] arr_asyncProcessor$AsyncSubscription2 = new AsyncSubscription[v - 1];
                System.arraycopy(arr_asyncProcessor$AsyncSubscription, 0, arr_asyncProcessor$AsyncSubscription2, 0, v1);
                System.arraycopy(arr_asyncProcessor$AsyncSubscription, v1 + 1, arr_asyncProcessor$AsyncSubscription2, v1, v - v1 - 1);
                arr_asyncProcessor$AsyncSubscription1 = arr_asyncProcessor$AsyncSubscription2;
            }
        }
        while(!this.subscribers.compareAndSet(arr_asyncProcessor$AsyncSubscription, arr_asyncProcessor$AsyncSubscription1));
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AsyncSubscription asyncProcessor$AsyncSubscription0) {
    }

    public static AsyncProcessor ekz() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
    }

    public Object getValue() {
        return this.subscribers.get() == AsyncProcessor.npn ? this.value : null;
    }

    @Deprecated
    public Object[] getValues() {
        Object object0 = this.getValue();
        return object0 == null ? new Object[0] : new Object[]{object0};
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasSubscribers() {
        return ((AsyncSubscription[])this.subscribers.get()).length != 0;
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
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

    @Override  // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }
}

