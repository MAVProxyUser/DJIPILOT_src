package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableCombineLatest extends Flowable {
    static final class CombineLatestCoordinator extends BasicIntQueueSubscription {
        final Subscriber actual;
        volatile boolean cancelled;
        final Function combiner;
        int completedSources;
        final boolean delayErrors;
        volatile boolean done;
        final AtomicReference error;
        final Object[] latest;
        int nonEmptySources;
        boolean outputFused;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final CombineLatestInnerSubscriber[] subscribers;

        CombineLatestCoordinator(Subscriber subscriber0, Function function0, int v, int v1, boolean z) {
            this.actual = subscriber0;
            this.combiner = function0;
            CombineLatestInnerSubscriber[] arr_flowableCombineLatest$CombineLatestInnerSubscriber = new CombineLatestInnerSubscriber[v];
            for(int v2 = 0; v2 < v; ++v2) {
                arr_flowableCombineLatest$CombineLatestInnerSubscriber[v2] = new CombineLatestInnerSubscriber(this, v2, v1);
            }
            this.subscribers = arr_flowableCombineLatest$CombineLatestInnerSubscriber;
            this.latest = new Object[v];
            this.queue = new SpscLinkedArrayQueue(v1);
            this.requested = new AtomicLong();
            this.error = new AtomicReference();
            this.delayErrors = z;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        void drain() {
        }

        void drainAsync() {
        }

        void drainOutput() {
            Subscriber subscriber0 = this.actual;
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
            int v = 1;
            do {
                if(this.cancelled) {
                    spscLinkedArrayQueue0.clear();
                    return;
                }
                Throwable throwable0 = (Throwable)this.error.get();
                if(throwable0 != null) {
                    spscLinkedArrayQueue0.clear();
                    subscriber0.onError(throwable0);
                    return;
                }
                boolean z = this.done;
                boolean z1 = spscLinkedArrayQueue0.isEmpty();
                if(!z1) {
                    subscriber0.onNext(null);
                }
                if((z) && (z1)) {
                    subscriber0.onComplete();
                    return;
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }

        void innerComplete(int v) {
        }

        void innerError(int v, Throwable throwable0) {
            if(ExceptionHelper.addThrowable(this.error, throwable0)) {
                if(!this.delayErrors) {
                    this.cancelAll();
                    this.done = true;
                    this.drain();
                    return;
                }
                this.innerComplete(v);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        void innerValue(int v, Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.queue.isEmpty();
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

        void subscribe(Publisher[] arr_publisher, int v) {
        }
    }

    static final class CombineLatestInnerSubscriber extends AtomicReference implements Subscriber {
        final int index;
        final int limit;
        final CombineLatestCoordinator parent;
        final int prefetch;
        int produced;
        private static final long serialVersionUID;

        CombineLatestInnerSubscriber(CombineLatestCoordinator flowableCombineLatest$CombineLatestCoordinator0, int v, int v1) {
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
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

        public void requestOne() {
        }
    }

    final Publisher[] array;
    final int bufferSize;
    final Function combiner;
    final boolean delayErrors;
    final Iterable iterable;

    public FlowableCombineLatest(Iterable iterable0, Function function0, int v, boolean z) {
        this.array = null;
        this.iterable = iterable0;
        this.combiner = function0;
        this.bufferSize = v;
        this.delayErrors = z;
    }

    public FlowableCombineLatest(Publisher[] arr_publisher, Function function0, int v, boolean z) {
        this.array = arr_publisher;
        this.iterable = null;
        this.combiner = function0;
        this.bufferSize = v;
        this.delayErrors = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {

        class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCombineLatest.1 implements Function {
            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCombineLatest.1() {
                FlowableCombineLatest.this = flowableCombineLatest0;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }
}

