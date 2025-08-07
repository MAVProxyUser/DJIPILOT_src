package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableFlatMap extends AbstractFlowableWithUpstream {
    static final class InnerSubscriber extends AtomicReference implements FlowableSubscriber, Disposable {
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

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

        void requestMore(long v) {
        }
    }

    static final class MergeSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Subscriber downstream;
        final AtomicThrowable errs;
        long lastId;
        int lastIndex;
        final Function mapper;
        final int maxConcurrency;
        static final InnerSubscriber[] njG;
        static final InnerSubscriber[] njH;
        volatile SimplePlainQueue queue;
        final AtomicLong requested;
        int scalarEmitted;
        final int scalarLimit;
        private static final long serialVersionUID;
        final AtomicReference subscribers;
        long uniqueId;
        Subscription upstream;

        static {
        }

        MergeSubscriber(Subscriber subscriber0, Function function0, boolean z, int v, int v1) {
        }

        SimpleQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscriber flowableFlatMap$InnerSubscriber0) {
            InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber1;
            do {
                InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (InnerSubscriber[])this.subscribers.get();
                int v = arr_flowableFlatMap$InnerSubscriber.length;
                if(v == 0) {
                    return;
                }
                int v1 = -1;
                for(int v2 = 0; v2 < v; ++v2) {
                    if(arr_flowableFlatMap$InnerSubscriber[v2] == flowableFlatMap$InnerSubscriber0) {
                        v1 = v2;
                        break;
                    }
                }
                if(v1 < 0) {
                    return;
                }
                if(v == 1) {
                    arr_flowableFlatMap$InnerSubscriber1 = MergeSubscriber.njG;
                }
                else {
                    InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber2 = new InnerSubscriber[v - 1];
                    System.arraycopy(arr_flowableFlatMap$InnerSubscriber, 0, arr_flowableFlatMap$InnerSubscriber2, 0, v1);
                    System.arraycopy(arr_flowableFlatMap$InnerSubscriber, v1 + 1, arr_flowableFlatMap$InnerSubscriber2, v1, v - v1 - 1);
                    arr_flowableFlatMap$InnerSubscriber1 = arr_flowableFlatMap$InnerSubscriber2;
                }
            }
            while(!this.subscribers.compareAndSet(arr_flowableFlatMap$InnerSubscriber, arr_flowableFlatMap$InnerSubscriber1));
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscriber flowableFlatMap$InnerSubscriber0, Throwable throwable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminate() {
        }

        void disposeAll() {
        }

        void drain() {
        }

        void drainLoop() {
            long v15;
            Object object4;
            int v13;
            InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber1;
            int v11;
            Subscriber subscriber0 = this.downstream;
            int v = 1;
            do {
            label_2:
                if(this.checkTerminate()) {
                    return;
                }
                SimplePlainQueue simplePlainQueue0 = this.queue;
                long v1 = this.requested.get();
                int v2 = v1 == 0x7FFFFFFFFFFFFFFFL ? 1 : 0;
                long v3 = 0L;
                if(simplePlainQueue0 != null) {
                    do {
                    label_9:
                        long v4 = 0L;
                        Object object0;
                        for(object0 = null; v1 != 0L; object0 = object1) {
                            Object object1 = simplePlainQueue0.poll();
                            if(this.checkTerminate()) {
                                return;
                            }
                            if(object1 == null) {
                                object0 = null;
                                break;
                            }
                            subscriber0.onNext(object1);
                            ++v3;
                            ++v4;
                            --v1;
                        }
                        if(v4 != 0L) {
                            v1 = v2 == 0 ? this.requested.addAndGet(-v4) : 0x7FFFFFFFFFFFFFFFL;
                        }
                        if(v1 != 0L && object0 != null) {
                            goto label_9;
                        }
                        break;
                    }
                    while(true);
                }
                boolean z = this.done;
                SimplePlainQueue simplePlainQueue1 = this.queue;
                InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (InnerSubscriber[])this.subscribers.get();
                int v5 = arr_flowableFlatMap$InnerSubscriber.length;
                if((z) && (simplePlainQueue1 == null || (simplePlainQueue1.isEmpty())) && v5 == 0) {
                    Throwable throwable0 = this.errs.terminate();
                    if(throwable0 != ExceptionHelper.TERMINATED) {
                        if(throwable0 == null) {
                            subscriber0.onComplete();
                            return;
                        }
                        subscriber0.onError(throwable0);
                    }
                    return;
                }
                if(v5 == 0) {
                    v15 = v3;
                    v11 = 0;
                }
                else {
                    long v6 = this.lastId;
                    int v7 = this.lastIndex;
                    if(v5 <= v7 || arr_flowableFlatMap$InnerSubscriber[v7].id != v6) {
                        if(v5 <= v7) {
                            v7 = 0;
                        }
                        int v8 = v7;
                        for(int v9 = 0; v9 < v5 && arr_flowableFlatMap$InnerSubscriber[v8].id != v6; ++v9) {
                            ++v8;
                            v8 = v8 == v5 ? 0 : v8 + 1;
                        }
                        this.lastIndex = v8;
                        this.lastId = arr_flowableFlatMap$InnerSubscriber[v8].id;
                        v7 = v8;
                    }
                    int v10 = v7;
                    v11 = 0;
                    int v12 = 0;
                    while(v12 < v5) {
                        if(this.checkTerminate()) {
                            return;
                        }
                        InnerSubscriber flowableFlatMap$InnerSubscriber0 = arr_flowableFlatMap$InnerSubscriber[v10];
                        Object object2 = null;
                        while(true) {
                            if(this.checkTerminate()) {
                                return;
                            }
                            SimpleQueue simpleQueue0 = flowableFlatMap$InnerSubscriber0.queue;
                            if(simpleQueue0 == null) {
                                arr_flowableFlatMap$InnerSubscriber1 = arr_flowableFlatMap$InnerSubscriber;
                                v13 = v5;
                                break;
                            }
                            v13 = v5;
                            Object object3 = object2;
                            arr_flowableFlatMap$InnerSubscriber1 = arr_flowableFlatMap$InnerSubscriber;
                            long v14 = 0L;
                            while(v1 != 0L) {
                                try {
                                    object4 = simpleQueue0.poll();
                                }
                                catch(Throwable throwable1) {
                                    Exceptions.throwIfFatal(throwable1);
                                    flowableFlatMap$InnerSubscriber0.dispose();
                                    this.errs.addThrowable(throwable1);
                                    if(!this.delayErrors) {
                                        this.upstream.cancel();
                                    }
                                    if(this.checkTerminate()) {
                                        return;
                                    }
                                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableFlatMap$InnerSubscriber0);
                                    ++v12;
                                    v11 = 1;
                                    goto label_115;
                                }
                                if(object4 == null) {
                                    object3 = null;
                                    break;
                                }
                                subscriber0.onNext(object4);
                                if(this.checkTerminate()) {
                                    return;
                                }
                                --v1;
                                ++v14;
                                object3 = object4;
                            }
                            if(v14 != 0L) {
                                v1 = v2 == 0 ? this.requested.addAndGet(-v14) : 0x7FFFFFFFFFFFFFFFL;
                                flowableFlatMap$InnerSubscriber0.requestMore(v14);
                            }
                            if(v1 == 0L || object3 == null) {
                                break;
                            }
                            arr_flowableFlatMap$InnerSubscriber = arr_flowableFlatMap$InnerSubscriber1;
                            v5 = v13;
                            object2 = object3;
                        }
                        if((flowableFlatMap$InnerSubscriber0.done) && (flowableFlatMap$InnerSubscriber0.queue == null || (flowableFlatMap$InnerSubscriber0.queue.isEmpty()))) {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableFlatMap$InnerSubscriber0);
                            if(this.checkTerminate()) {
                                return;
                            }
                            ++v3;
                            v11 = 1;
                        }
                        if(v1 == 0L) {
                            goto label_120;
                        }
                        v10 = v10 + 1 == v13 ? 0 : v10 + 1;
                    label_115:
                        ++v12;
                        arr_flowableFlatMap$InnerSubscriber = arr_flowableFlatMap$InnerSubscriber1;
                        v5 = v13;
                    }
                    arr_flowableFlatMap$InnerSubscriber1 = arr_flowableFlatMap$InnerSubscriber;
                label_120:
                    this.lastIndex = v10;
                    this.lastId = arr_flowableFlatMap$InnerSubscriber1[v10].id;
                    v15 = v3;
                }
                if(v15 != 0L && !this.cancelled) {
                    this.upstream.request(v15);
                }
                if(v11 != 0) {
                    v = v;
                    goto label_2;
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }

        SimpleQueue eiU() {
        }

        void eiV() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Object object1;
            Publisher publisher0;
            if(this.done) {
                return;
            }
            try {
                publisher0 = (Publisher)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.upstream.cancel();
                this.onError(throwable0);
                return;
            }
            if((publisher0 instanceof Callable)) {
                try {
                    object1 = ((Callable)publisher0).call();
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    this.errs.addThrowable(throwable1);
                    this.drain();
                    return;
                }
                if(object1 != null) {
                    this.tryEmitScalar(object1);
                    return;
                }
                if(this.maxConcurrency != 0x7FFFFFFF && !this.cancelled) {
                    int v = this.scalarEmitted + 1;
                    this.scalarEmitted = v;
                    int v1 = this.scalarLimit;
                    if(v == v1) {
                        this.scalarEmitted = 0;
                        this.upstream.request(((long)v1));
                        return;
                    }
                }
            }
            else {
                long v2 = this.uniqueId;
                this.uniqueId = 1L + v2;
                InnerSubscriber flowableFlatMap$InnerSubscriber0 = new InnerSubscriber(this, v2);
                if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableFlatMap$InnerSubscriber0)) {
                    publisher0.subscribe(flowableFlatMap$InnerSubscriber0);
                }
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        void tryEmitScalar(Object object0) {
        }
    }

    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public FlowableFlatMap(Flowable flowable0, Function function0, boolean z, int v, int v1) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static FlowableSubscriber Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Function function0, boolean z, int v, int v1) {
    }
}

