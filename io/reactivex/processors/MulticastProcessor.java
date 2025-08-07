package io.reactivex.processors;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class MulticastProcessor extends FlowableProcessor {
    static final class MulticastSubscription extends AtomicLong implements Subscription {
        final Subscriber downstream;
        long emitted;
        final MulticastProcessor parent;
        private static final long serialVersionUID;

        MulticastSubscription(Subscriber subscriber0, MulticastProcessor multicastProcessor0) {
            this.downstream = subscriber0;
            this.parent = multicastProcessor0;
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }

        void onComplete() {
        }

        void onError(Throwable throwable0) {
        }

        void onNext(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                do {
                    long v1 = this.get();
                    if(v1 == 0x8000000000000000L) {
                        return;
                    }
                    long v2 = 0x7FFFFFFFFFFFFFFFL;
                    if(v1 == 0x7FFFFFFFFFFFFFFFL) {
                        return;
                    }
                    long v3 = v1 + v;
                    if(v3 >= 0L) {
                        v2 = v3;
                    }
                }
                while(!this.compareAndSet(v1, v2));
                this.parent.drain();
            }
        }
    }

    final int bufferSize;
    int consumed;
    volatile boolean done;
    volatile Throwable error;
    int fusionMode;
    final int limit;
    final boolean npr;
    static final MulticastSubscription[] nps;
    static final MulticastSubscription[] npt;
    final AtomicBoolean once;
    volatile SimpleQueue queue;
    final AtomicReference subscribers;
    final AtomicReference upstream;
    final AtomicInteger wip;

    static {
    }

    MulticastProcessor(int v, boolean z) {
    }

    public static MulticastProcessor Illlllllllllllllllllllllllll(int v, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MulticastSubscription multicastProcessor$MulticastSubscription0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MulticastSubscription multicastProcessor$MulticastSubscription0) {
    }

    public static MulticastProcessor Wz(int v) {
    }

    void drain() {
        boolean z1;
        Object object1;
        Object object0;
        if(this.wip.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference0 = this.subscribers;
        int v = this.consumed;
        int v1 = this.limit;
        int v2 = this.fusionMode;
        int v3 = 1;
        while(true) {
        label_7:
            SimpleQueue simpleQueue0 = this.queue;
            if(simpleQueue0 == null) {
                break;
            }
            MulticastSubscription[] arr_multicastProcessor$MulticastSubscription = (MulticastSubscription[])atomicReference0.get();
            if(arr_multicastProcessor$MulticastSubscription.length == 0) {
                break;
            }
            long v4 = -1L;
            for(int v5 = 0; v5 < arr_multicastProcessor$MulticastSubscription.length; ++v5) {
                MulticastSubscription multicastProcessor$MulticastSubscription0 = arr_multicastProcessor$MulticastSubscription[v5];
                long v6 = multicastProcessor$MulticastSubscription0.get();
                if(v6 >= 0L) {
                    v4 = v4 == -1L ? v6 - multicastProcessor$MulticastSubscription0.emitted : Math.min(v4, v6 - multicastProcessor$MulticastSubscription0.emitted);
                }
            }
            int v7 = v;
            while(true) {
            label_21:
                int v8 = Long.compare(v4, 0L);
                if(v8 <= 0) {
                    break;
                }
                MulticastSubscription[] arr_multicastProcessor$MulticastSubscription1 = (MulticastSubscription[])atomicReference0.get();
                if(arr_multicastProcessor$MulticastSubscription1 == MulticastProcessor.npt) {
                    simpleQueue0.clear();
                    return;
                }
                if(arr_multicastProcessor$MulticastSubscription != arr_multicastProcessor$MulticastSubscription1) {
                    v = v7;
                    goto label_7;
                }
                boolean z = this.done;
                try {
                    object0 = simpleQueue0.poll();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    SubscriptionHelper.cancel(this.upstream);
                    object1 = null;
                    this.error = throwable0;
                    this.done = true;
                    z1 = true;
                    goto label_42;
                }
                z1 = z;
                object1 = object0;
            label_42:
                int v9 = object1 == null ? 1 : 0;
                if((z1) && v9 != 0) {
                    Throwable throwable1 = this.error;
                    if(throwable1 == null) {
                        MulticastSubscription[] arr_multicastProcessor$MulticastSubscription3 = (MulticastSubscription[])atomicReference0.getAndSet(MulticastProcessor.npt);
                        for(int v11 = 0; v11 < arr_multicastProcessor$MulticastSubscription3.length; ++v11) {
                            arr_multicastProcessor$MulticastSubscription3[v11].onComplete();
                        }
                    }
                    else {
                        MulticastSubscription[] arr_multicastProcessor$MulticastSubscription2 = (MulticastSubscription[])atomicReference0.getAndSet(MulticastProcessor.npt);
                        for(int v10 = 0; v10 < arr_multicastProcessor$MulticastSubscription2.length; ++v10) {
                            arr_multicastProcessor$MulticastSubscription2[v10].onError(throwable1);
                        }
                    }
                    return;
                }
                if(v9 != 0) {
                    break;
                }
                for(int v12 = 0; v12 < arr_multicastProcessor$MulticastSubscription.length; ++v12) {
                    arr_multicastProcessor$MulticastSubscription[v12].onNext(object1);
                }
                --v4;
                if(v2 == 1) {
                    goto label_21;
                }
                if(v7 + 1 == v1) {
                    ((Subscription)this.upstream.get()).request(((long)v1));
                    v7 = 0;
                    goto label_21;
                }
                ++v7;
            }
            if(v8 == 0) {
                MulticastSubscription[] arr_multicastProcessor$MulticastSubscription4 = (MulticastSubscription[])atomicReference0.get();
                if(arr_multicastProcessor$MulticastSubscription4 == MulticastProcessor.npt) {
                    simpleQueue0.clear();
                    return;
                }
                if(arr_multicastProcessor$MulticastSubscription != arr_multicastProcessor$MulticastSubscription4) {
                    v = v7;
                    goto label_7;
                }
                if((this.done) && (simpleQueue0.isEmpty())) {
                    Throwable throwable2 = this.error;
                    if(throwable2 == null) {
                        MulticastSubscription[] arr_multicastProcessor$MulticastSubscription6 = (MulticastSubscription[])atomicReference0.getAndSet(MulticastProcessor.npt);
                        for(int v14 = 0; v14 < arr_multicastProcessor$MulticastSubscription6.length; ++v14) {
                            arr_multicastProcessor$MulticastSubscription6[v14].onComplete();
                        }
                    }
                    else {
                        MulticastSubscription[] arr_multicastProcessor$MulticastSubscription5 = (MulticastSubscription[])atomicReference0.getAndSet(MulticastProcessor.npt);
                        for(int v13 = 0; v13 < arr_multicastProcessor$MulticastSubscription5.length; ++v13) {
                            arr_multicastProcessor$MulticastSubscription5[v13].onError(throwable2);
                        }
                    }
                    return;
                }
                v = v7;
                break;
            }
            v = v7;
            break;
        }
        v3 = this.wip.addAndGet(-v3);
        if(v3 != 0) {
            goto label_7;
        }
    }

    public static MulticastProcessor ekC() {
    }

    public void ekD() {
        if(SubscriptionHelper.setOnce(this.upstream, EmptySubscription.INSTANCE)) {
            this.queue = new SpscLinkedArrayQueue(this.bufferSize);
        }
    }

    @Override  // io.reactivex.processors.FlowableProcessor
    public Throwable getThrowable() {
        return this.once.get() ? this.error : null;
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

    public void start() {
    }

    public static MulticastProcessor xb(boolean z) {
    }
}

