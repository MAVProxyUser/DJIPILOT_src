package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCache extends AbstractObservableWithUpstream implements Observer {
    static final class CacheDisposable extends AtomicInteger implements Disposable {
        volatile boolean disposed;
        final Observer downstream;
        long index;
        Node node;
        int offset;
        final ObservableCache parent;
        private static final long serialVersionUID;

        CacheDisposable(Observer observer0, ObservableCache observableCache0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class Node {
        volatile Node nlJ;
        final Object[] values;

        Node(int v) {
        }
    }

    final int capacityHint;
    volatile boolean done;
    Throwable error;
    int njr;
    static final CacheDisposable[] nlF;
    static final CacheDisposable[] nlG;
    final Node nlH;
    Node nlI;
    final AtomicReference observers;
    final AtomicBoolean once;
    volatile long size;

    static {
    }

    public ObservableCache(Observable observable0, int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDisposable observableCache$CacheDisposable0) {
        if(observableCache$CacheDisposable0.getAndIncrement() != 0) {
            return;
        }
        long v = observableCache$CacheDisposable0.index;
        int v1 = observableCache$CacheDisposable0.offset;
        Node observableCache$Node0 = observableCache$CacheDisposable0.node;
        Observer observer0 = observableCache$CacheDisposable0.downstream;
        int v2 = this.capacityHint;
        int v3 = 1;
        do {
        label_8:
            if(observableCache$CacheDisposable0.disposed) {
                observableCache$CacheDisposable0.node = null;
                return;
            }
            int v4 = this.size == v ? 1 : 0;
            if((this.done) && v4 != 0) {
                observableCache$CacheDisposable0.node = null;
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    observer0.onError(throwable0);
                    return;
                }
                observer0.onComplete();
                return;
            }
            if(v4 == 0) {
                if(v1 == v2) {
                    observableCache$Node0 = observableCache$Node0.nlJ;
                    v1 = 0;
                }
                observer0.onNext(observableCache$Node0.values[v1]);
                ++v1;
                ++v;
                goto label_8;
            }
            observableCache$CacheDisposable0.index = v;
            observableCache$CacheDisposable0.offset = v1;
            observableCache$CacheDisposable0.node = observableCache$Node0;
            v3 = observableCache$CacheDisposable0.addAndGet(-v3);
        }
        while(v3 != 0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDisposable observableCache$CacheDisposable0) {
        CacheDisposable[] arr_observableCache$CacheDisposable1;
        do {
            CacheDisposable[] arr_observableCache$CacheDisposable = (CacheDisposable[])this.observers.get();
            int v = arr_observableCache$CacheDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = -1;
            for(int v2 = 0; v2 < v; ++v2) {
                if(arr_observableCache$CacheDisposable[v2] == observableCache$CacheDisposable0) {
                    v1 = v2;
                    break;
                }
            }
            if(v1 < 0) {
                return;
            }
            if(v == 1) {
                arr_observableCache$CacheDisposable1 = ObservableCache.nlF;
            }
            else {
                CacheDisposable[] arr_observableCache$CacheDisposable2 = new CacheDisposable[v - 1];
                System.arraycopy(arr_observableCache$CacheDisposable, 0, arr_observableCache$CacheDisposable2, 0, v1);
                System.arraycopy(arr_observableCache$CacheDisposable, v1 + 1, arr_observableCache$CacheDisposable2, v1, v - v1 - 1);
                arr_observableCache$CacheDisposable1 = arr_observableCache$CacheDisposable2;
            }
        }
        while(!this.observers.compareAndSet(arr_observableCache$CacheDisposable, arr_observableCache$CacheDisposable1));
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDisposable observableCache$CacheDisposable0) {
        do {
            CacheDisposable[] arr_observableCache$CacheDisposable = (CacheDisposable[])this.observers.get();
            if(arr_observableCache$CacheDisposable == ObservableCache.nlG) {
                return;
            }
            CacheDisposable[] arr_observableCache$CacheDisposable1 = new CacheDisposable[arr_observableCache$CacheDisposable.length + 1];
            System.arraycopy(arr_observableCache$CacheDisposable, 0, arr_observableCache$CacheDisposable1, 0, arr_observableCache$CacheDisposable.length);
            arr_observableCache$CacheDisposable1[arr_observableCache$CacheDisposable.length] = observableCache$CacheDisposable0;
        }
        while(!this.observers.compareAndSet(arr_observableCache$CacheDisposable, arr_observableCache$CacheDisposable1));
    }

    long eiT() {
        return this.size;
    }

    boolean hasObservers() {
        return ((CacheDisposable[])this.observers.get()).length != 0;
    }

    boolean isConnected() {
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

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

