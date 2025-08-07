package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.flowables.GroupedFlowable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableGroupBy extends AbstractFlowableWithUpstream {
    public static final class GroupBySubscriber extends BasicIntQueueSubscription implements Subscriber {
        static final Object NULL_KEY;
        final Subscriber actual;
        final int bufferSize;
        final AtomicBoolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final AtomicInteger groupCount;
        final Map groups;
        final Function keySelector;
        boolean outputFused;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;
        final Function valueSelector;

        static {
        }

        public GroupBySubscriber(Subscriber subscriber0, Function function0, Function function1, int v, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        public void cancel(Object object0) {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void drain() {
        }

        void drainFused() {
        }

        void drainNormal() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            for(Object object0: this.groups.values()) {
                ((GroupedUnicast)object0).onError(throwable0);
            }
            this.groups.clear();
            this.error = throwable0;
            this.done = true;
            this.drain();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        public GroupedFlowable poll() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(this.requested, v);
                this.drain();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    static final class GroupedUnicast extends GroupedFlowable {
        final State state;

        protected GroupedUnicast(Object object0, State flowableGroupBy$State0) {
        }

        public static GroupedUnicast createWith(Object object0, int v, GroupBySubscriber flowableGroupBy$GroupBySubscriber0, boolean z) {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Flowable
        public void subscribeActual(Subscriber subscriber0) {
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

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, boolean z2) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        void drain() {
        }

        void drainFused() {
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
            Subscriber subscriber0 = (Subscriber)this.actual.get();
            int v = 1;
            while(true) {
            label_3:
                if(subscriber0 != null) {
                    if(this.cancelled.get()) {
                        spscLinkedArrayQueue0.clear();
                        return;
                    }
                    boolean z = this.done;
                    if((z) && !this.delayError) {
                        Throwable throwable0 = this.error;
                        if(throwable0 != null) {
                            spscLinkedArrayQueue0.clear();
                            subscriber0.onError(throwable0);
                            return;
                        }
                    }
                    subscriber0.onNext(null);
                    if(z) {
                        Throwable throwable1 = this.error;
                        if(throwable1 != null) {
                            subscriber0.onError(throwable1);
                            return;
                        }
                        subscriber0.onComplete();
                        return;
                    }
                }
                v = this.addAndGet(-v);
                if(v == 0) {
                    return;
                }
                if(subscriber0 != null) {
                    goto label_3;
                }
                subscriber0 = (Subscriber)this.actual.get();
            }
        }

        void drainNormal() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
            this.queue.offer(object0);
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Publisher
        public void subscribe(Subscriber subscriber0) {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Function keySelector;
    final Function valueSelector;

    public FlowableGroupBy(Publisher publisher0, Function function0, Function function1, int v, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

