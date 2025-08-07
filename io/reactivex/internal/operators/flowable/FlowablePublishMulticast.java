package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowablePublishMulticast extends AbstractFlowableWithUpstream {
    static final class MulticastProcessor extends Flowable implements FlowableSubscriber, Disposable {
        int consumed;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        static final MulticastSubscription[] njX;
        static final MulticastSubscription[] njY;
        final int prefetch;
        volatile SimpleQueue queue;
        int sourceMode;
        final AtomicReference subscribers;
        final AtomicReference upstream;
        final AtomicInteger wip;

        static {
        }

        MulticastProcessor(int v, boolean z) {
        }

        @Override  // io.reactivex.Flowable
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MulticastSubscription flowablePublishMulticast$MulticastSubscription0) {
            MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription1;
            do {
                MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription = (MulticastSubscription[])this.subscribers.get();
                int v = arr_flowablePublishMulticast$MulticastSubscription.length;
                if(v == 0) {
                    return;
                }
                int v1 = -1;
                for(int v2 = 0; v2 < v; ++v2) {
                    if(arr_flowablePublishMulticast$MulticastSubscription[v2] == flowablePublishMulticast$MulticastSubscription0) {
                        v1 = v2;
                        break;
                    }
                }
                if(v1 < 0) {
                    return;
                }
                if(v == 1) {
                    arr_flowablePublishMulticast$MulticastSubscription1 = MulticastProcessor.njX;
                }
                else {
                    MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription2 = new MulticastSubscription[v - 1];
                    System.arraycopy(arr_flowablePublishMulticast$MulticastSubscription, 0, arr_flowablePublishMulticast$MulticastSubscription2, 0, v1);
                    System.arraycopy(arr_flowablePublishMulticast$MulticastSubscription, v1 + 1, arr_flowablePublishMulticast$MulticastSubscription2, v1, v - v1 - 1);
                    arr_flowablePublishMulticast$MulticastSubscription1 = arr_flowablePublishMulticast$MulticastSubscription2;
                }
            }
            while(!this.subscribers.compareAndSet(arr_flowablePublishMulticast$MulticastSubscription, arr_flowablePublishMulticast$MulticastSubscription1));
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MulticastSubscription flowablePublishMulticast$MulticastSubscription0) {
        }

        void completeAll() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
            MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription1;
            Object object0;
            if(this.wip.getAndIncrement() != 0) {
                return;
            }
            SimpleQueue simpleQueue0 = this.queue;
            int v = this.consumed;
            int v1 = this.limit;
            int v2 = this.sourceMode == 1 ? 0 : 1;
            AtomicReference atomicReference0 = this.subscribers;
            MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription = (MulticastSubscription[])atomicReference0.get();
            int v3 = v;
            int v4 = 1;
            while(true) {
                if(simpleQueue0 == null || arr_flowablePublishMulticast$MulticastSubscription.length == 0) {
                    goto label_95;
                }
                int v5 = arr_flowablePublishMulticast$MulticastSubscription.length;
                long v6 = 0x7FFFFFFFFFFFFFFFL;
                int v7 = 0;
                while(v7 < arr_flowablePublishMulticast$MulticastSubscription.length) {
                    MulticastSubscription flowablePublishMulticast$MulticastSubscription0 = arr_flowablePublishMulticast$MulticastSubscription[v7];
                    long v8 = flowablePublishMulticast$MulticastSubscription0.get() - flowablePublishMulticast$MulticastSubscription0.emitted;
                    if(v8 == 0x8000000000000000L) {
                        --v5;
                    }
                    else if(v6 > v8) {
                        v6 = v8;
                    }
                    ++v7;
                    atomicReference0 = atomicReference0;
                }
                AtomicReference atomicReference1 = atomicReference0;
                if(v5 == 0) {
                    v6 = 0L;
                }
                do {
                    int v9 = Long.compare(v6, 0L);
                    if(v9 == 0) {
                        goto label_78;
                    }
                    if(this.isDisposed()) {
                        simpleQueue0.clear();
                        return;
                    }
                    boolean z = this.done;
                    if((z) && !this.delayError) {
                        Throwable throwable0 = this.error;
                        if(throwable0 != null) {
                            this.errorAll(throwable0);
                            return;
                        }
                    }
                    try {
                        object0 = simpleQueue0.poll();
                    }
                    catch(Throwable throwable1) {
                        Exceptions.throwIfFatal(throwable1);
                        SubscriptionHelper.cancel(this.upstream);
                        this.errorAll(throwable1);
                        return;
                    }
                    int v10 = object0 == null ? 1 : 0;
                    if((z) && v10 != 0) {
                        Throwable throwable2 = this.error;
                        if(throwable2 != null) {
                            this.errorAll(throwable2);
                            return;
                        }
                        this.completeAll();
                        return;
                    }
                    if(v10 != 0) {
                        goto label_78;
                    }
                    int v12 = 0;
                    for(int v11 = 0; v11 < arr_flowablePublishMulticast$MulticastSubscription.length; ++v11) {
                        MulticastSubscription flowablePublishMulticast$MulticastSubscription1 = arr_flowablePublishMulticast$MulticastSubscription[v11];
                        long v13 = flowablePublishMulticast$MulticastSubscription1.get();
                        if(v13 == 0x8000000000000000L) {
                            v12 = 1;
                        }
                        else {
                            if(v13 != 0x7FFFFFFFFFFFFFFFL) {
                                ++flowablePublishMulticast$MulticastSubscription1.emitted;
                            }
                            flowablePublishMulticast$MulticastSubscription1.downstream.onNext(object0);
                        }
                    }
                    --v6;
                    if(v2 != 0) {
                        ++v3;
                        if(v3 == v1) {
                            ((Subscription)this.upstream.get()).request(((long)v1));
                            v3 = 0;
                        }
                    }
                    arr_flowablePublishMulticast$MulticastSubscription1 = (MulticastSubscription[])atomicReference1.get();
                }
                while(v12 == 0 && arr_flowablePublishMulticast$MulticastSubscription1 == arr_flowablePublishMulticast$MulticastSubscription);
                arr_flowablePublishMulticast$MulticastSubscription = arr_flowablePublishMulticast$MulticastSubscription1;
                goto label_103;
            label_78:
                if(v9 == 0) {
                    if(this.isDisposed()) {
                        simpleQueue0.clear();
                        return;
                    }
                    boolean z1 = this.done;
                    if((z1) && !this.delayError) {
                        Throwable throwable3 = this.error;
                        if(throwable3 != null) {
                            this.errorAll(throwable3);
                            return;
                        }
                    }
                    if((z1) && (simpleQueue0.isEmpty())) {
                        Throwable throwable4 = this.error;
                        if(throwable4 != null) {
                            this.errorAll(throwable4);
                            return;
                        }
                        this.completeAll();
                        return;
                    label_95:
                        atomicReference1 = atomicReference0;
                    }
                }
                this.consumed = v3;
                v4 = this.wip.addAndGet(-v4);
                if(v4 == 0) {
                    return;
                }
                if(simpleQueue0 == null) {
                    simpleQueue0 = this.queue;
                }
                arr_flowablePublishMulticast$MulticastSubscription = (MulticastSubscription[])atomicReference1.get();
            label_103:
                atomicReference0 = atomicReference1;
            }
        }

        void errorAll(Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.error = throwable0;
            this.done = true;
            this.drain();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    static final class MulticastSubscription extends AtomicLong implements Subscription {
        final Subscriber downstream;
        long emitted;
        final MulticastProcessor parent;
        private static final long serialVersionUID;

        MulticastSubscription(Subscriber subscriber0, MulticastProcessor flowablePublishMulticast$MulticastProcessor0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        public boolean isCancelled() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.addCancel(this, v);
                this.parent.drain();
            }
        }
    }

    static final class OutputCanceller implements FlowableSubscriber, Subscription {
        final Subscriber downstream;
        final MulticastProcessor njZ;
        Subscription upstream;

        OutputCanceller(Subscriber subscriber0, MulticastProcessor flowablePublishMulticast$MulticastProcessor0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
            this.njZ.dispose();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final boolean delayError;
    final Function njA;
    final int prefetch;

    public FlowablePublishMulticast(Flowable flowable0, Function function0, int v, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

