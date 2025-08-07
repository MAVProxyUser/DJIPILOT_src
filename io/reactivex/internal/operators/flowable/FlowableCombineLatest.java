package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableCombineLatest extends Flowable {
    static final class CombineLatestCoordinator extends BasicIntQueueSubscription {
        volatile boolean cancelled;
        final Function combiner;
        int completedSources;
        final boolean delayErrors;
        volatile boolean done;
        final Subscriber downstream;
        final AtomicReference error;
        final Object[] latest;
        int nonEmptySources;
        boolean outputFused;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CombineLatestInnerSubscriber[] subscribers;

        CombineLatestCoordinator(Subscriber subscriber0, Function function0, int v, int v1, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher[] arr_publisher, int v) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        void drain() {
        }

        void drainAsync() {
        }

        void drainOutput() {
        }

        void innerComplete(int v) {
            synchronized(this) {
                Object[] arr_object = this.latest;
                if(arr_object[v] != null) {
                    int v1 = this.completedSources + 1;
                    if(v1 == arr_object.length) {
                        this.done = true;
                        this.drain();
                        return;
                    }
                    this.completedSources = v1;
                    return;
                }
                this.done = true;
            }
            this.drain();
        }

        void innerError(int v, Throwable throwable0) {
        }

        void innerValue(int v, Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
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

    static final class CombineLatestInnerSubscriber extends AtomicReference implements FlowableSubscriber {
        final int index;
        final int limit;
        final CombineLatestCoordinator parent;
        final int prefetch;
        int produced;
        private static final long serialVersionUID;

        CombineLatestInnerSubscriber(CombineLatestCoordinator flowableCombineLatest$CombineLatestCoordinator0, int v, int v1) {
            this.parent = flowableCombineLatest$CombineLatestCoordinator0;
            this.index = v;
            this.prefetch = v1;
            this.limit = v1 - (v1 >> 2);
        }

        public void cancel() {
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

        public void requestOne() {
        }
    }

    final class SingletonArrayFunc implements Function {
        final FlowableCombineLatest nju;

        SingletonArrayFunc(FlowableCombineLatest flowableCombineLatest0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.nju.combiner.apply(new Object[]{object0});
        }
    }

    final int bufferSize;
    final Function combiner;
    final boolean delayErrors;
    final Iterable iterable;
    final Publisher[] njt;

    public FlowableCombineLatest(Iterable iterable0, Function function0, int v, boolean z) {
    }

    public FlowableCombineLatest(Publisher[] arr_publisher, Function function0, int v, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

