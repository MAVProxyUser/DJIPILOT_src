package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.util.LinkedArrayList;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCache extends AbstractObservableWithUpstream {
    static final class CacheState extends LinkedArrayList implements Observer {
        static final ReplayDisposable[] EMPTY;
        static final ReplayDisposable[] TERMINATED;
        final SequentialDisposable connection;
        volatile boolean isConnected;
        final AtomicReference observers;
        final Observable source;
        boolean sourceDone;

        static {
            CacheState.EMPTY = new ReplayDisposable[0];
            CacheState.TERMINATED = new ReplayDisposable[0];
        }

        CacheState(Observable observable0, int v) {
        }

        public boolean addChild(ReplayDisposable observableCache$ReplayDisposable0) {
        }

        public void connect() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(!this.sourceDone) {
                this.sourceDone = true;
                this.add(NotificationLite.complete());
                this.connection.dispose();
                ReplayDisposable[] arr_observableCache$ReplayDisposable = (ReplayDisposable[])this.observers.getAndSet(CacheState.TERMINATED);
                for(int v = 0; v < arr_observableCache$ReplayDisposable.length; ++v) {
                    arr_observableCache$ReplayDisposable[v].replay();
                }
            }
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

        public void removeChild(ReplayDisposable observableCache$ReplayDisposable0) {
        }
    }

    static final class ReplayDisposable extends AtomicInteger implements Disposable {
        volatile boolean cancelled;
        final Observer child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        int index;
        private static final long serialVersionUID;
        final CacheState state;

        ReplayDisposable(Observer observer0, CacheState observableCache$CacheState0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.state.removeChild(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        public void replay() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            Observer observer0 = this.child;
            int v = 1;
            do {
                if(this.cancelled) {
                    return;
                }
                int v1 = this.state.size();
                if(v1 != 0) {
                    Object[] arr_object = this.currentBuffer;
                    if(arr_object == null) {
                        arr_object = this.state.head();
                        this.currentBuffer = arr_object;
                    }
                    int v2 = arr_object.length - 1;
                    int v3 = this.index;
                    int v4 = this.currentIndexInBuffer;
                    while(v3 < v1) {
                        if(this.cancelled) {
                            return;
                        }
                        if(v4 == v2) {
                            arr_object = (Object[])arr_object[v2];
                            v4 = 0;
                        }
                        if(NotificationLite.accept(arr_object[v4], observer0)) {
                            return;
                        }
                        ++v4;
                        ++v3;
                    }
                    if(this.cancelled) {
                        return;
                    }
                    this.index = v3;
                    this.currentIndexInBuffer = v4;
                    this.currentBuffer = arr_object;
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }
    }

    final AtomicBoolean once;
    final CacheState state;

    private ObservableCache(Observable observable0, CacheState observableCache$CacheState0) {
    }

    int cachedEventCount() {
        return this.state.size();
    }

    public static Observable from(Observable observable0) {
        return ObservableCache.from(observable0, 16);
    }

    public static Observable from(Observable observable0, int v) {
    }

    boolean hasObservers() {
    }

    boolean isConnected() {
        return this.state.isConnected;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        ReplayDisposable observableCache$ReplayDisposable0 = new ReplayDisposable(observer0, this.state);
        observer0.onSubscribe(observableCache$ReplayDisposable0);
        this.state.addChild(observableCache$ReplayDisposable0);
        if(!this.once.get() && (this.once.compareAndSet(false, true))) {
            this.state.connect();
        }
        observableCache$ReplayDisposable0.replay();
    }
}

