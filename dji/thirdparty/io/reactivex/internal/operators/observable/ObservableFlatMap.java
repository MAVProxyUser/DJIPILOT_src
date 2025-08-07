package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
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
        }

        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class MergeObserver extends AtomicInteger implements Observer, Disposable {
        static final InnerObserver[] CANCELLED;
        static final InnerObserver[] EMPTY;
        final Observer actual;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final AtomicThrowable errors;
        long lastId;
        int lastIndex;
        final Function mapper;
        final int maxConcurrency;
        final AtomicReference observers;
        volatile SimplePlainQueue queue;
        Disposable s;
        private static final long serialVersionUID;
        Queue sources;
        long uniqueId;
        int wip;

        static {
        }

        MergeObserver(Observer observer0, Function function0, boolean z, int v, int v1) {
        }

        void addInner(InnerObserver observableFlatMap$InnerObserver0) {
        }

        boolean checkTerminate() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        boolean disposeAll() {
        }

        void drain() {
        }

        void drainLoop() {
            ObservableSource observableSource0;
            Object object1;
            Observer observer0 = this.actual;
            int v = 1;
            do {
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
                if((z) && (simplePlainQueue1 == null || (simplePlainQueue1.isEmpty())) && v1 == 0) {
                    if(((Throwable)this.errors.get()) == null) {
                        observer0.onComplete();
                        return;
                    }
                    observer0.onError(this.errors.terminate());
                    return;
                }
                int v2 = 0;
                if(v1 != 0) {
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
                    int v7 = v4;
                    int v8 = 0;
                    int v9 = 0;
                    while(v8 < v1) {
                        if(this.checkTerminate()) {
                            return;
                        }
                        InnerObserver observableFlatMap$InnerObserver0 = arr_observableFlatMap$InnerObserver[v7];
                        if(this.checkTerminate()) {
                            return;
                        }
                        SimpleQueue simpleQueue0 = observableFlatMap$InnerObserver0.queue;
                        if(simpleQueue0 != null) {
                            try {
                                do {
                                    object1 = simpleQueue0.poll();
                                    goto label_62;
                                }
                                while(true);
                            }
                            catch(Throwable throwable0) {
                            }
                            Exceptions.throwIfFatal(throwable0);
                            observableFlatMap$InnerObserver0.dispose();
                            this.errors.addThrowable(throwable0);
                            if(this.checkTerminate()) {
                                return;
                            }
                            this.removeInner(observableFlatMap$InnerObserver0);
                            ++v8;
                            v9 = 1;
                            goto label_76;
                        label_62:
                            if(object1 == null) {
                                goto label_67;
                            }
                            observer0.onNext(object1);
                            if(!this.checkTerminate()) {
                                object1 = simpleQueue0.poll();
                                goto label_62;
                            }
                            return;
                        }
                    label_67:
                        if((observableFlatMap$InnerObserver0.done) && (observableFlatMap$InnerObserver0.queue == null || (observableFlatMap$InnerObserver0.queue.isEmpty()))) {
                            this.removeInner(observableFlatMap$InnerObserver0);
                            if(this.checkTerminate()) {
                                return;
                            }
                            v9 = 1;
                        }
                        ++v7;
                        if(v7 == v1) {
                            v7 = 0;
                        }
                    label_76:
                        ++v8;
                    }
                    this.lastIndex = v7;
                    this.lastId = arr_observableFlatMap$InnerObserver[v7].id;
                    v2 = v9;
                }
                if(v2 != 0) {
                    if(this.maxConcurrency == 0x7FFFFFFF) {
                        goto label_2;
                    }
                    synchronized(this) {
                        observableSource0 = (ObservableSource)this.sources.poll();
                        if(observableSource0 == null) {
                            --this.wip;
                            goto label_2;
                        }
                    }
                    this.subscribeInner(observableSource0);
                    goto label_2;
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        void removeInner(InnerObserver observableFlatMap$InnerObserver0) {
            InnerObserver[] arr_observableFlatMap$InnerObserver1;
            do {
                InnerObserver[] arr_observableFlatMap$InnerObserver = (InnerObserver[])this.observers.get();
                int v = arr_observableFlatMap$InnerObserver.length;
                if(v == 0) {
                    return;
                }
                int v1 = -1;
                for(int v2 = 0; v2 < v; ++v2) {
                    if(arr_observableFlatMap$InnerObserver[v2] == observableFlatMap$InnerObserver0) {
                        v1 = v2;
                        break;
                    }
                }
                if(v1 < 0) {
                    return;
                }
                if(v == 1) {
                    arr_observableFlatMap$InnerObserver1 = MergeObserver.EMPTY;
                }
                else {
                    InnerObserver[] arr_observableFlatMap$InnerObserver2 = new InnerObserver[v - 1];
                    System.arraycopy(arr_observableFlatMap$InnerObserver, 0, arr_observableFlatMap$InnerObserver2, 0, v1);
                    System.arraycopy(arr_observableFlatMap$InnerObserver, v1 + 1, arr_observableFlatMap$InnerObserver2, v1, v - v1 - 1);
                    arr_observableFlatMap$InnerObserver1 = arr_observableFlatMap$InnerObserver2;
                }
            }
            while(!this.observers.compareAndSet(arr_observableFlatMap$InnerObserver, arr_observableFlatMap$InnerObserver1));
        }

        void subscribeInner(ObservableSource observableSource0) {
            while((observableSource0 instanceof Callable)) {
                this.tryEmitScalar(((Callable)observableSource0));
                if(this.maxConcurrency == 0x7FFFFFFF) {
                    return;
                }
                synchronized(this) {
                    observableSource0 = (ObservableSource)this.sources.poll();
                    if(observableSource0 == null) {
                        --this.wip;
                        return;
                    }
                }
            }
            long v = this.uniqueId;
            this.uniqueId = 1L + v;
            InnerObserver observableFlatMap$InnerObserver0 = new InnerObserver(this, v);
            this.addInner(observableFlatMap$InnerObserver0);
            observableSource0.subscribe(observableFlatMap$InnerObserver0);
        }

        void tryEmit(Object object0, InnerObserver observableFlatMap$InnerObserver0) {
        }

        void tryEmitScalar(Callable callable0) {
        }
    }

    final int bufferSize;
    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public ObservableFlatMap(ObservableSource observableSource0, Function function0, boolean z, int v, int v1) {
        super(observableSource0);
        this.mapper = function0;
        this.delayErrors = z;
        this.maxConcurrency = v;
        this.bufferSize = v1;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

