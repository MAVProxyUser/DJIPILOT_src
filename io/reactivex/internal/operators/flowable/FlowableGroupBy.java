package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.flowables.GroupedFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableGroupBy extends AbstractFlowableWithUpstream {
    static final class EvictionAction implements Consumer {
        final Queue evictedGroups;

        EvictionAction(Queue queue0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GroupedUnicast flowableGroupBy$GroupedUnicast0) {
            this.evictedGroups.offer(flowableGroupBy$GroupedUnicast0);
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((GroupedUnicast)object0));
        }
    }

    public static final class GroupBySubscriber extends BasicIntQueueSubscription implements FlowableSubscriber {
        static final Object NULL_KEY;
        final int bufferSize;
        final AtomicBoolean cancelled;
        final boolean delayError;
        boolean done;
        final Subscriber downstream;
        Throwable error;
        final Queue evictedGroups;
        volatile boolean finished;
        final AtomicInteger groupCount;
        final Map groups;
        final Function keySelector;
        boolean outputFused;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;
        final Function valueSelector;

        static {
        }

        public GroupBySubscriber(Subscriber subscriber0, Function function0, Function function1, int v, boolean z, Map map0, Queue queue0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            if(this.cancelled.compareAndSet(false, true)) {
                this.eiX();
                if(this.groupCount.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        public void cancel(Object object0) {
            if(object0 == null) {
                object0 = GroupBySubscriber.NULL_KEY;
            }
            this.groups.remove(object0);
            if(this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
                if(this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void drain() {
        }

        void drainFused() {
        }

        void drainNormal() {
        }

        private void eiX() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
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
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
                subscription0.request(((long)this.bufferSize));
            }
        }

        public GroupedFlowable poll() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    static final class GroupedUnicast extends GroupedFlowable {
        final State njK;

        protected GroupedUnicast(Object object0, State flowableGroupBy$State0) {
        }

        @Override  // io.reactivex.Flowable
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        }

        public static GroupedUnicast Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, GroupBySubscriber flowableGroupBy$GroupBySubscriber0, boolean z) {
        }

        public void onComplete() {
            this.njK.onComplete();
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
        }
    }

    static final class State extends BasicIntQueueSubscription implements Publisher {
        final AtomicReference actual;
        final AtomicBoolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final Object key;
        final AtomicBoolean once;
        boolean outputFused;
        final GroupBySubscriber parent;
        int produced;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;

        State(int v, GroupBySubscriber flowableGroupBy$GroupBySubscriber0, Object object0, boolean z) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0, boolean z2) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            if(this.outputFused) {
                this.drainFused();
                return;
            }
            this.drainNormal();
        }

        void drainFused() {
        }

        void drainNormal() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object object0 = this.queue.poll();
            if(object0 != null) {
                ++this.produced;
                return object0;
            }
            int v = this.produced;
            if(v != 0) {
                this.produced = 0;
                this.parent.upstream.request(((long)v));
            }
            return null;
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(this.requested, v);
                this.drain();
            }
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override  // org.reactivestreams.Publisher
        public void subscribe(Subscriber subscriber0) {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Function keySelector;
    final Function njJ;
    final Function valueSelector;

    public FlowableGroupBy(Flowable flowable0, Function function0, Function function1, int v, boolean z, Function function2) {
        super(flowable0);
        this.keySelector = function0;
        this.valueSelector = function1;
        this.bufferSize = v;
        this.delayError = z;
        this.njJ = function2;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

