package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableFlattenIterable extends AbstractFlowableWithUpstream {
    static final class FlattenIterableSubscriber extends BasicIntQueueSubscription implements Subscriber {
        final Subscriber actual;
        volatile boolean cancelled;
        int consumed;
        Iterator current;
        volatile boolean done;
        final AtomicReference error;
        int fusionMode;
        final int limit;
        final Function mapper;
        final int prefetch;
        SimpleQueue queue;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;

        FlattenIterableSubscriber(Subscriber subscriber0, Function function0, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, SimpleQueue simpleQueue0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void consumedOne(boolean z) {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.current != null && !this.current.hasNext() || (this.queue.isEmpty());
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

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            return (v & 1) == 0 || this.fusionMode != 1 ? 0 : 1;
        }
    }

    final Function mapper;
    final int prefetch;

    public FlowableFlattenIterable(Publisher publisher0, Function function0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

