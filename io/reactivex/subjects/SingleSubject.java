package io.reactivex.subjects;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleSubject extends Single implements SingleObserver {
    static final class SingleDisposable extends AtomicReference implements Disposable {
        final SingleObserver downstream;
        private static final long serialVersionUID;

        SingleDisposable(SingleObserver singleObserver0, SingleSubject singleSubject0) {
            this.downstream = singleObserver0;
            this.lazySet(singleSubject0);
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == null;
        }
    }

    Throwable error;
    static final SingleDisposable[] nqe;
    static final SingleDisposable[] nqf;
    final AtomicReference observers;
    final AtomicBoolean once;
    Object value;

    static {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleDisposable singleSubject$SingleDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleDisposable singleSubject$SingleDisposable0) {
        do {
            SingleDisposable[] arr_singleSubject$SingleDisposable = (SingleDisposable[])this.observers.get();
            if(arr_singleSubject$SingleDisposable == SingleSubject.nqf) {
                return false;
            }
            SingleDisposable[] arr_singleSubject$SingleDisposable1 = new SingleDisposable[arr_singleSubject$SingleDisposable.length + 1];
            System.arraycopy(arr_singleSubject$SingleDisposable, 0, arr_singleSubject$SingleDisposable1, 0, arr_singleSubject$SingleDisposable.length);
            arr_singleSubject$SingleDisposable1[arr_singleSubject$SingleDisposable.length] = singleSubject$SingleDisposable0;
        }
        while(!this.observers.compareAndSet(arr_singleSubject$SingleDisposable, arr_singleSubject$SingleDisposable1));
        return true;
    }

    @CheckReturnValue
    public static SingleSubject ekX() {
        return new SingleSubject();
    }

    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public boolean hasObservers() {
    }

    public boolean hasThrowable() {
        return this.observers.get() == SingleSubject.nqf && this.error != null;
    }

    public boolean hasValue() {
        return this.observers.get() == SingleSubject.nqf && this.value != null;
    }

    int observerCount() {
    }

    @Override  // io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }
}

