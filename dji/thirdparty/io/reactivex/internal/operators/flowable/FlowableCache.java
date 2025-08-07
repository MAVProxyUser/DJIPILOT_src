package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.io.reactivex.internal.util.LinkedArrayList;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableCache extends AbstractFlowableWithUpstream {
    static final class CacheState extends LinkedArrayList implements Subscriber {
        static final ReplaySubscription[] EMPTY;
        static final ReplaySubscription[] TERMINATED;
        final AtomicReference connection;
        volatile boolean isConnected;
        final Flowable source;
        boolean sourceDone;
        final AtomicReference subscribers;

        static {
        }

        CacheState(Flowable flowable0, int v) {
        }

        public void addChild(ReplaySubscription flowableCache$ReplaySubscription0) {
        }

        public void connect() {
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
        }

        public void removeChild(ReplaySubscription flowableCache$ReplaySubscription0) {
            do {
                ReplaySubscription[] arr_flowableCache$ReplaySubscription = (ReplaySubscription[])this.subscribers.get();
                if(arr_flowableCache$ReplaySubscription.length == 0) {
                    return;
                }
                int v = -1;
                for(int v1 = 0; v1 < arr_flowableCache$ReplaySubscription.length; ++v1) {
                    if(arr_flowableCache$ReplaySubscription[v1].equals(flowableCache$ReplaySubscription0)) {
                        v = v1;
                        break;
                    }
                }
                if(v < 0) {
                    return;
                }
                if(arr_flowableCache$ReplaySubscription.length == 1) {
                    return;
                }
                ReplaySubscription[] arr_flowableCache$ReplaySubscription1 = new ReplaySubscription[arr_flowableCache$ReplaySubscription.length - 1];
                System.arraycopy(arr_flowableCache$ReplaySubscription, 0, arr_flowableCache$ReplaySubscription1, 0, v);
                System.arraycopy(arr_flowableCache$ReplaySubscription, v + 1, arr_flowableCache$ReplaySubscription1, v, arr_flowableCache$ReplaySubscription.length - v - 1);
            }
            while(!this.subscribers.compareAndSet(arr_flowableCache$ReplaySubscription, arr_flowableCache$ReplaySubscription1));
        }
    }

    static final class ReplaySubscription extends AtomicInteger implements Subscription {
        private static final long CANCELLED;
        final Subscriber child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        int index;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CacheState state;

        ReplaySubscription(Subscriber subscriber0, CacheState flowableCache$CacheState0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        public void replay() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                do {
                    long v1 = this.requested.get();
                    if(v1 == -1L) {
                        return;
                    }
                }
                while(!this.requested.compareAndSet(v1, BackpressureHelper.addCap(v1, v)));
                this.replay();
            }
        }
    }

    final AtomicBoolean once;
    final CacheState state;

    public FlowableCache(Flowable flowable0, int v) {
    }

    int cachedEventCount() {
    }

    boolean hasSubscribers() {
    }

    boolean isConnected() {
        return this.state.isConnected;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

