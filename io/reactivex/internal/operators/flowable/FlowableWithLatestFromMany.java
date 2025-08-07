package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWithLatestFromMany extends AbstractFlowableWithUpstream {
    final class SingletonArrayFunc implements Function {
        final FlowableWithLatestFromMany nkI;

        SingletonArrayFunc(FlowableWithLatestFromMany flowableWithLatestFromMany0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class WithLatestFromSubscriber extends AtomicInteger implements ConditionalSubscriber, Subscription {
        final Function combiner;
        volatile boolean done;
        final Subscriber downstream;
        final AtomicThrowable error;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final WithLatestInnerSubscriber[] subscribers;
        final AtomicReference upstream;
        final AtomicReferenceArray values;

        WithLatestFromSubscriber(Subscriber subscriber0, Function function0, int v) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher[] arr_publisher, int v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            WithLatestInnerSubscriber[] arr_flowableWithLatestFromMany$WithLatestInnerSubscriber = this.subscribers;
            for(int v = 0; v < arr_flowableWithLatestFromMany$WithLatestInnerSubscriber.length; ++v) {
                arr_flowableWithLatestFromMany$WithLatestInnerSubscriber[v].dispose();
            }
        }

        void cancelAllBut(int v) {
        }

        void innerComplete(int v, boolean z) {
        }

        void innerError(int v, Throwable throwable0) {
        }

        void innerNext(int v, Object object0) {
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

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class WithLatestInnerSubscriber extends AtomicReference implements FlowableSubscriber {
        boolean hasValue;
        final int index;
        final WithLatestFromSubscriber parent;
        private static final long serialVersionUID;

        WithLatestInnerSubscriber(WithLatestFromSubscriber flowableWithLatestFromMany$WithLatestFromSubscriber0, int v) {
        }

        void dispose() {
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
    }

    final Function combiner;
    final Publisher[] nkH;
    final Iterable otherIterable;

    public FlowableWithLatestFromMany(Flowable flowable0, Iterable iterable0, Function function0) {
    }

    public FlowableWithLatestFromMany(Flowable flowable0, Publisher[] arr_publisher, Function function0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        int v;
        Publisher[] arr_publisher = this.nkH;
        if(arr_publisher == null) {
            arr_publisher = new Publisher[8];
            try {
                Iterator iterator0 = this.otherIterable.iterator();
                v = 0;
                while(true) {
                label_5:
                    if(!iterator0.hasNext()) {
                        goto label_18;
                    }
                    Object object0 = iterator0.next();
                    if(v == arr_publisher.length) {
                        arr_publisher = (Publisher[])Arrays.copyOf(arr_publisher, (v >> 1) + v);
                    }
                    arr_publisher[v] = (Publisher)object0;
                    break;
                }
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                EmptySubscription.error(throwable0, subscriber0);
                return;
            }
            ++v;
            goto label_5;
        }
        else {
            v = arr_publisher.length;
        }
    label_18:
        if(v == 0) {
            new FlowableMap(this.nja, new SingletonArrayFunc(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscriber0);
            return;
        }
        WithLatestFromSubscriber flowableWithLatestFromMany$WithLatestFromSubscriber0 = new WithLatestFromSubscriber(subscriber0, this.combiner, v);
        subscriber0.onSubscribe(flowableWithLatestFromMany$WithLatestFromSubscriber0);
        flowableWithLatestFromMany$WithLatestFromSubscriber0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_publisher, v);
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableWithLatestFromMany$WithLatestFromSubscriber0);
    }
}

