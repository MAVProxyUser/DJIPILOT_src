package io.reactivex.subjects;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableSubject extends Completable implements CompletableObserver {
    static final class CompletableDisposable extends AtomicReference implements Disposable {
        final CompletableObserver downstream;
        private static final long serialVersionUID;

        CompletableDisposable(CompletableObserver completableObserver0, CompletableSubject completableSubject0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    Throwable error;
    static final CompletableDisposable[] npU;
    static final CompletableDisposable[] npV;
    final AtomicReference observers;
    final AtomicBoolean once;

    static {
    }

    CompletableSubject() {
        this.once = new AtomicBoolean();
        this.observers = new AtomicReference(CompletableSubject.npU);
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableDisposable completableSubject$CompletableDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableDisposable completableSubject$CompletableDisposable0) {
    }

    @CheckReturnValue
    public static CompletableSubject ekR() {
        return new CompletableSubject();
    }

    public Throwable getThrowable() {
        return this.observers.get() == CompletableSubject.npV ? this.error : null;
    }

    public boolean hasComplete() {
    }

    public boolean hasObservers() {
    }

    public boolean hasThrowable() {
    }

    int observerCount() {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onComplete() {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable0) {
        if(this.observers.get() == CompletableSubject.npV) {
            disposable0.dispose();
        }
    }
}

