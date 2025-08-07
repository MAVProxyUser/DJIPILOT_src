package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableRefCount extends Observable {
    static final class RefConnection extends AtomicReference implements Consumer, Runnable {
        boolean connected;
        boolean disconnectedEarly;
        final ObservableRefCount parent;
        private static final long serialVersionUID;
        long subscriberCount;
        Disposable timer;

        RefConnection(ObservableRefCount observableRefCount0) {
        }

        public void Wwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        @Override
        public void run() {
        }
    }

    static final class RefCountObserver extends AtomicBoolean implements Observer, Disposable {
        final RefConnection connection;
        final Observer downstream;
        final ObservableRefCount parent;
        private static final long serialVersionUID;
        Disposable upstream;

        RefCountObserver(Observer observer0, ObservableRefCount observableRefCount0, RefConnection observableRefCount$RefConnection0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
            if(this.compareAndSet(false, true)) {
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.connection);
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
            if(this.compareAndSet(false, true)) {
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.connection);
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    RefConnection connection;
    final int n;
    final ConnectableObservable nlz;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public ObservableRefCount(ConnectableObservable connectableObservable0) {
    }

    public ObservableRefCount(ConnectableObservable connectableObservable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        this.nlz = connectableObservable0;
        this.n = v;
        this.timeout = v1;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RefConnection observableRefCount$RefConnection0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RefConnection observableRefCount$RefConnection0) {
        synchronized(this) {
            if(this.connection != null && this.connection == observableRefCount$RefConnection0) {
                this.connection = null;
                if(observableRefCount$RefConnection0.timer != null) {
                    observableRefCount$RefConnection0.timer.dispose();
                }
            }
            long v = observableRefCount$RefConnection0.subscriberCount - 1L;
            observableRefCount$RefConnection0.subscriberCount = v;
            if(v == 0L) {
                if((this.nlz instanceof Disposable)) {
                    ((Disposable)this.nlz).dispose();
                }
                else if((this.nlz instanceof ResettableConnectable)) {
                    Disposable disposable0 = (Disposable)observableRefCount$RefConnection0.get();
                    ((ResettableConnectable)this.nlz).Wwwwwwwwwwwwwwwwwwww(disposable0);
                }
            }
            return;
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RefConnection observableRefCount$RefConnection0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

