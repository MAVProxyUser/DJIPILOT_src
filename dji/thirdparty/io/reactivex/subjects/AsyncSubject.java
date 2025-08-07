package dji.thirdparty.io.reactivex.subjects;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.observers.DeferredScalarDisposable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class AsyncSubject extends Subject {
    static final class AsyncDisposable extends DeferredScalarDisposable {
        final AsyncSubject parent;
        private static final long serialVersionUID;

        AsyncDisposable(Observer observer0, AsyncSubject asyncSubject0) {
            super(observer0);
            this.parent = asyncSubject0;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.DeferredScalarDisposable
        public void dispose() {
        }

        void onComplete() {
            if(!this.isDisposed()) {
                this.actual.onComplete();
            }
        }

        void onError(Throwable throwable0) {
        }
    }

    static final AsyncDisposable[] EMPTY;
    static final AsyncDisposable[] TERMINATED;
    Throwable error;
    final AtomicReference subscribers;
    Object value;

    static {
    }

    boolean add(AsyncDisposable asyncSubject$AsyncDisposable0) {
    }

    public static AsyncSubject create() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
        return this.subscribers.get() == AsyncSubject.TERMINATED && this.value != null;
    }

    void nullOnNext() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        Object object0 = this.subscribers.get();
        AsyncDisposable[] arr_asyncSubject$AsyncDisposable = AsyncSubject.TERMINATED;
        if(object0 == arr_asyncSubject$AsyncDisposable) {
            RxJavaPlugins.onError(throwable0);
            return;
        }
        this.value = null;
        this.error = throwable0;
        AsyncDisposable[] arr_asyncSubject$AsyncDisposable1 = (AsyncDisposable[])this.subscribers.getAndSet(arr_asyncSubject$AsyncDisposable);
        for(int v = 0; v < arr_asyncSubject$AsyncDisposable1.length; ++v) {
            arr_asyncSubject$AsyncDisposable1[v].onError(throwable0);
        }
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    void remove(AsyncDisposable asyncSubject$AsyncDisposable0) {
        AsyncDisposable[] arr_asyncSubject$AsyncDisposable1;
        do {
            AsyncDisposable[] arr_asyncSubject$AsyncDisposable = (AsyncDisposable[])this.subscribers.get();
            int v = arr_asyncSubject$AsyncDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = -1;
            for(int v2 = 0; v2 < v; ++v2) {
                if(arr_asyncSubject$AsyncDisposable[v2] == asyncSubject$AsyncDisposable0) {
                    v1 = v2;
                    break;
                }
            }
            if(v1 < 0) {
                return;
            }
            if(v == 1) {
                arr_asyncSubject$AsyncDisposable1 = AsyncSubject.EMPTY;
            }
            else {
                AsyncDisposable[] arr_asyncSubject$AsyncDisposable2 = new AsyncDisposable[v - 1];
                System.arraycopy(arr_asyncSubject$AsyncDisposable, 0, arr_asyncSubject$AsyncDisposable2, 0, v1);
                System.arraycopy(arr_asyncSubject$AsyncDisposable, v1 + 1, arr_asyncSubject$AsyncDisposable2, v1, v - v1 - 1);
                arr_asyncSubject$AsyncDisposable1 = arr_asyncSubject$AsyncDisposable2;
            }
        }
        while(!this.subscribers.compareAndSet(arr_asyncSubject$AsyncDisposable, arr_asyncSubject$AsyncDisposable1));
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

