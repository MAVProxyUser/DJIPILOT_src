package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMap extends AbstractObservableWithUpstream {
    static final class InnerObserver extends AtomicReference implements Observer {
        volatile boolean done;
        int fusionMode;
        final long id;
        final MergeObserver parent;
        volatile SimpleQueue queue;
        private static final long serialVersionUID;

        InnerObserver(MergeObserver observableFlatMap$MergeObserver0, long v) {
            this.id = v;
            this.parent = observableFlatMap$MergeObserver0;
        }

        public void dispose() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class MergeObserver extends AtomicInteger implements Observer, Disposable {
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable errors;
        long lastId;
        int lastIndex;
        final Function mapper;
        final int maxConcurrency;
        static final InnerObserver[] nlS;
        static final InnerObserver[] nlT;
        final AtomicReference observers;
        volatile SimplePlainQueue queue;
        private static final long serialVersionUID;
        Queue sources;
        long uniqueId;
        Disposable upstream;
        int wip;

        static {
        }

        MergeObserver(Observer observer0, Function function0, boolean z, int v, int v1) {
        }

        boolean Wwwwwwwwwwwww(Callable callable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMap$InnerObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, InnerObserver observableFlatMap$InnerObserver0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerObserver observableFlatMap$InnerObserver0) {
            do {
                InnerObserver[] arr_observableFlatMap$InnerObserver = (InnerObserver[])this.observers.get();
                if(arr_observableFlatMap$InnerObserver == MergeObserver.nlT) {
                    observableFlatMap$InnerObserver0.dispose();
                    return false;
                }
                InnerObserver[] arr_observableFlatMap$InnerObserver1 = new InnerObserver[arr_observableFlatMap$InnerObserver.length + 1];
                System.arraycopy(arr_observableFlatMap$InnerObserver, 0, arr_observableFlatMap$InnerObserver1, 0, arr_observableFlatMap$InnerObserver.length);
                arr_observableFlatMap$InnerObserver1[arr_observableFlatMap$InnerObserver.length] = observableFlatMap$InnerObserver0;
            }
            while(!this.observers.compareAndSet(arr_observableFlatMap$InnerObserver, arr_observableFlatMap$InnerObserver1));
            return true;
        }

        boolean checkTerminate() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        boolean disposeAll() {
        }

        void drain() {
            if(this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }

        void drainLoop() {
            ObservableSource observableSource0;
            Object object1;
            int v8;
            int v2;
            Observer observer0 = this.downstream;
            int v = 1;
        label_2:
            if(this.checkTerminate()) {
                return;
            }
            SimplePlainQueue simplePlainQueue0 = this.queue;
            if(simplePlainQueue0 != null) {
                while(true) {
                    if(this.checkTerminate()) {
                        return;
                    }
                    Object object0 = simplePlainQueue0.poll();
                    if(object0 == null) {
                        break;
                    }
                    observer0.onNext(object0);
                }
            }
            boolean z = this.done;
            SimplePlainQueue simplePlainQueue1 = this.queue;
            InnerObserver[] arr_observableFlatMap$InnerObserver = (InnerObserver[])this.observers.get();
            int v1 = arr_observableFlatMap$InnerObserver.length;
            if(this.maxConcurrency == 0x7FFFFFFF) {
                v2 = 0;
            }
            else {
                synchronized(this) {
                    v2 = this.sources.size();
                }
            }
            if((z) && (simplePlainQueue1 == null || (simplePlainQueue1.isEmpty())) && v1 == 0 && v2 == 0) {
                Throwable throwable1 = this.errors.terminate();
                if(throwable1 != ExceptionHelper.TERMINATED) {
                    if(throwable1 == null) {
                        observer0.onComplete();
                        return;
                    }
                    observer0.onError(throwable1);
                }
                return;
            }
            if(v1 == 0) {
                v8 = 0;
            }
            else {
                long v3 = this.lastId;
                int v4 = this.lastIndex;
                if(v1 <= v4 || arr_observableFlatMap$InnerObserver[v4].id != v3) {
                    if(v1 <= v4) {
                        v4 = 0;
                    }
                    int v5 = v4;
                    for(int v6 = 0; v6 < v1 && arr_observableFlatMap$InnerObserver[v5].id != v3; ++v6) {
                        ++v5;
                        v5 = v5 == v1 ? 0 : v5 + 1;
                    }
                    this.lastIndex = v5;
                    this.lastId = arr_observableFlatMap$InnerObserver[v5].id;
                    v4 = v5;
                }
                int v7 = 0;
                v8 = 0;
                while(v7 < v1) {
                    if(this.checkTerminate()) {
                        return;
                    }
                    InnerObserver observableFlatMap$InnerObserver0 = arr_observableFlatMap$InnerObserver[v4];
                    SimpleQueue simpleQueue0 = observableFlatMap$InnerObserver0.queue;
                    if(simpleQueue0 != null) {
                        try {
                            do {
                            label_57:
                                object1 = simpleQueue0.poll();
                                break;
                            }
                            while(true);
                        }
                        catch(Throwable throwable2) {
                            Exceptions.throwIfFatal(throwable2);
                            observableFlatMap$InnerObserver0.dispose();
                            this.errors.addThrowable(throwable2);
                            if(this.checkTerminate()) {
                                return;
                            }
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableFlatMap$InnerObserver0);
                            ++v8;
                            ++v4;
                            if(v4 == v1) {
                                v4 = 0;
                            }
                            goto label_84;
                        }
                        if(object1 == null) {
                            goto label_76;
                        }
                        observer0.onNext(object1);
                        if(!this.checkTerminate()) {
                            goto label_57;
                        }
                        return;
                    }
                label_76:
                    if((observableFlatMap$InnerObserver0.done) && (observableFlatMap$InnerObserver0.queue == null || (observableFlatMap$InnerObserver0.queue.isEmpty()))) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableFlatMap$InnerObserver0);
                        if(this.checkTerminate()) {
                            return;
                        }
                        ++v8;
                    }
                    ++v4;
                    if(v4 == v1) {
                        v4 = 0;
                    }
                label_84:
                    ++v7;
                }
                this.lastIndex = v4;
                this.lastId = arr_observableFlatMap$InnerObserver[v4].id;
            }
            if(v8 != 0) {
                if(this.maxConcurrency == 0x7FFFFFFF) {
                    goto label_2;
                }
                while(true) {
                    if(v8 == 0) {
                        goto label_2;
                    }
                    __monitor_enter(this);
                    try {
                        observableSource0 = (ObservableSource)this.sources.poll();
                        if(observableSource0 == null) {
                            --this.wip;
                            __monitor_exit(this);
                        }
                        else {
                            __monitor_exit(this);
                            goto label_105;
                        label_102:
                            __monitor_exit(this);
                            throw throwable3;
                        }
                        goto label_106;
                    }
                    catch(Throwable throwable3) {
                        goto label_102;
                    }
                    throw throwable3;
                label_105:
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableSource0);
                label_106:
                    --v8;
                }
            }
            v = this.addAndGet(-v);
            if(v != 0) {
                goto label_2;
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public ObservableFlatMap(ObservableSource observableSource0, Function function0, boolean z, int v, int v1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

