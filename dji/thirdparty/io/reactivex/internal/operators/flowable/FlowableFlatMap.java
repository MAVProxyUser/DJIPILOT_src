package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableFlatMap extends AbstractFlowableWithUpstream {
    static final class InnerSubscriber extends AtomicReference implements Disposable, Subscriber {
        final int bufferSize;
        volatile boolean done;
        int fusionMode;
        final long id;
        final int limit;
        final MergeSubscriber parent;
        long produced;
        volatile SimpleQueue queue;
        private static final long serialVersionUID;

        InnerSubscriber(MergeSubscriber flowableFlatMap$MergeSubscriber0, long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

        void requestMore(long v) {
            if(this.fusionMode != 1) {
                long v1 = this.produced + v;
                if(v1 >= ((long)this.limit)) {
                    this.produced = 0L;
                    ((Subscription)this.get()).request(v1);
                    return;
                }
                this.produced = v1;
            }
        }
    }

    static final class MergeSubscriber extends AtomicInteger implements Subscriber, Subscription {
        static final InnerSubscriber[] CANCELLED;
        static final InnerSubscriber[] EMPTY;
        final Subscriber actual;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final AtomicThrowable errs;
        long lastId;
        int lastIndex;
        final Function mapper;
        final int maxConcurrency;
        volatile SimplePlainQueue queue;
        final AtomicLong requested;
        Subscription s;
        int scalarEmitted;
        final int scalarLimit;
        private static final long serialVersionUID;
        final AtomicReference subscribers;
        long uniqueId;

        static {
        }

        MergeSubscriber(Subscriber subscriber0, Function function0, boolean z, int v, int v1) {
        }

        void addInner(InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminate() {
        }

        void disposeAll() {
        }

        void drain() {
        }

        void drainLoop() {
        }

        SimpleQueue getInnerQueue(InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        }

        SimpleQueue getMainQueue() {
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

        void removeInner(InnerSubscriber flowableFlatMap$InnerSubscriber0) {
            InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber1;
            do {
                InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (InnerSubscriber[])this.subscribers.get();
                if(arr_flowableFlatMap$InnerSubscriber == MergeSubscriber.CANCELLED || arr_flowableFlatMap$InnerSubscriber == MergeSubscriber.EMPTY) {
                    return;
                }
                int v = -1;
                for(int v1 = 0; v1 < arr_flowableFlatMap$InnerSubscriber.length; ++v1) {
                    if(arr_flowableFlatMap$InnerSubscriber[v1] == flowableFlatMap$InnerSubscriber0) {
                        v = v1;
                        break;
                    }
                }
                if(v < 0) {
                    return;
                }
                if(arr_flowableFlatMap$InnerSubscriber.length == 1) {
                    arr_flowableFlatMap$InnerSubscriber1 = MergeSubscriber.EMPTY;
                }
                else {
                    InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber2 = new InnerSubscriber[arr_flowableFlatMap$InnerSubscriber.length - 1];
                    System.arraycopy(arr_flowableFlatMap$InnerSubscriber, 0, arr_flowableFlatMap$InnerSubscriber2, 0, v);
                    System.arraycopy(arr_flowableFlatMap$InnerSubscriber, v + 1, arr_flowableFlatMap$InnerSubscriber2, v, arr_flowableFlatMap$InnerSubscriber.length - v - 1);
                    arr_flowableFlatMap$InnerSubscriber1 = arr_flowableFlatMap$InnerSubscriber2;
                }
            }
            while(!this.subscribers.compareAndSet(arr_flowableFlatMap$InnerSubscriber, arr_flowableFlatMap$InnerSubscriber1));
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        void tryEmit(Object object0, InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        }

        void tryEmitScalar(Object object0) {
        }
    }

    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public FlowableFlatMap(Publisher publisher0, Function function0, boolean z, int v, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        if(FlowableScalarXMap.tryScalarXMapSubscribe(this.source, subscriber0, this.mapper)) {
            return;
        }
        this.source.subscribe(new MergeSubscriber(subscriber0, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
    }
}

