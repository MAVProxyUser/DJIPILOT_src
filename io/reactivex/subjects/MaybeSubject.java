package io.reactivex.subjects;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSubject extends Maybe implements MaybeObserver {
    static final class MaybeDisposable extends AtomicReference implements Disposable {
        final MaybeObserver downstream;
        private static final long serialVersionUID;

        MaybeDisposable(MaybeObserver maybeObserver0, MaybeSubject maybeSubject0) {
            this.downstream = maybeObserver0;
            this.lazySet(maybeSubject0);
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    Throwable error;
    static final MaybeDisposable[] npW;
    static final MaybeDisposable[] npX;
    final AtomicReference observers;
    final AtomicBoolean once;
    Object value;

    static {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeDisposable maybeSubject$MaybeDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeDisposable maybeSubject$MaybeDisposable0) {
    }

    public static MaybeSubject ekS() {
    }

    public Throwable getThrowable() {
        return this.observers.get() == MaybeSubject.npX ? this.error : null;
    }

    public Object getValue() {
    }

    public boolean hasComplete() {
    }

    public boolean hasObservers() {
    }

    public boolean hasThrowable() {
    }

    public boolean hasValue() {
    }

    int observerCount() {
        return ((MaybeDisposable[])this.observers.get()).length;
    }

    @Override  // io.reactivex.MaybeObserver
    public void onComplete() {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onError(Throwable throwable0) {
        ObjectHelper.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.once.compareAndSet(false, true)) {
            this.error = throwable0;
            MaybeDisposable[] arr_maybeSubject$MaybeDisposable = (MaybeDisposable[])this.observers.getAndSet(MaybeSubject.npX);
            for(int v = 0; v < arr_maybeSubject$MaybeDisposable.length; ++v) {
                arr_maybeSubject$MaybeDisposable[v].downstream.onError(throwable0);
            }
        }
        else {
            RxJavaPlugins.onError(throwable0);
        }
    }

    @Override  // io.reactivex.MaybeObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onSuccess(Object object0) {
    }
}

