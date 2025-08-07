package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

public final class ObservableRefCount extends AbstractObservableWithUpstream {
    final class ConnectionObserver extends AtomicReference implements Observer, Disposable {
        final CompositeDisposable currentBase;
        final Disposable resource;
        private static final long serialVersionUID;
        final Observer subscriber;

        ConnectionObserver(ObservableRefCount observableRefCount0, Observer observer0, CompositeDisposable compositeDisposable0, Disposable disposable0) {
        }

        void cleanup() {
            ObservableRefCount.this.lock.lock();
            try {
                if(ObservableRefCount.this.baseDisposable == this.currentBase) {
                    ObservableRefCount.this.baseDisposable.dispose();
                    ObservableRefCount.this.baseDisposable = new CompositeDisposable();
                    ObservableRefCount.this.subscriptionCount.set(0);
                }
            }
            catch(Throwable throwable0) {
                ObservableRefCount.this.lock.unlock();
                throw throwable0;
            }
            ObservableRefCount.this.lock.unlock();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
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

    volatile CompositeDisposable baseDisposable;
    final ReentrantLock lock;
    final ConnectableObservable source;
    final AtomicInteger subscriptionCount;

    public ObservableRefCount(ConnectableObservable connectableObservable0) {
    }

    private Disposable disconnect(CompositeDisposable compositeDisposable0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRefCount.2 implements Runnable {
            final CompositeDisposable val$current;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRefCount.2(ObservableRefCount observableRefCount0, CompositeDisposable compositeDisposable0) {
            }

            @Override
            public void run() {
            }
        }

    }

    void doSubscribe(Observer observer0, CompositeDisposable compositeDisposable0) {
    }

    private Consumer onSubscribe(Observer observer0, AtomicBoolean atomicBoolean0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRefCount.1 implements Consumer {
            final Observer val$observer;
            final AtomicBoolean val$writeLocked;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRefCount.1(ObservableRefCount observableRefCount0, Observer observer0, AtomicBoolean atomicBoolean0) {
            }

            public void accept(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

