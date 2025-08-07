package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class AsyncSubject extends Subject {
    static final class AsyncDisposable extends DeferredScalarDisposable {
        final AsyncSubject parent;
        private static final long serialVersionUID;

        AsyncDisposable(Observer observer0, AsyncSubject asyncSubject0) {
        }

        @Override  // io.reactivex.internal.observers.DeferredScalarDisposable
        public void dispose() {
        }

        void onComplete() {
            if(!this.isDisposed()) {
                this.downstream.onComplete();
            }
        }

        void onError(Throwable throwable0) {
            if(this.isDisposed()) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.downstream.onError(throwable0);
        }
    }

    Throwable error;
    static final AsyncDisposable[] npP;
    static final AsyncDisposable[] npQ;
    final AtomicReference subscribers;
    Object value;

    static {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AsyncDisposable asyncSubject$AsyncDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AsyncDisposable asyncSubject$AsyncDisposable0) {
    }

    public static AsyncSubject ekP() {
    }

    @Override  // io.reactivex.subjects.Subject
    public Throwable getThrowable() {
    }

    public Object getValue() {
        return this.subscribers.get() == AsyncSubject.npQ ? this.value : null;
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    public boolean hasValue() {
    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
        ObjectHelper.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.subscribers.get() == AsyncSubject.npQ) {
            return;
        }
        this.value = object0;
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

