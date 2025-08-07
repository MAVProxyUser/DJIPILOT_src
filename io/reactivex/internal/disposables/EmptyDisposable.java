package io.reactivex.internal.disposables;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.internal.fuseable.QueueDisposable;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EmptyDisposable extends Enum implements QueueDisposable {
    public static final enum EmptyDisposable INSTANCE;
    public static final enum EmptyDisposable NEVER;
    private static final EmptyDisposable[] nia;

    static {
    }

    private EmptyDisposable(String s, int v) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    public static void complete(CompletableObserver completableObserver0) {
    }

    public static void complete(MaybeObserver maybeObserver0) {
    }

    public static void complete(Observer observer0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public static void error(Throwable throwable0, CompletableObserver completableObserver0) {
    }

    public static void error(Throwable throwable0, MaybeObserver maybeObserver0) {
    }

    public static void error(Throwable throwable0, Observer observer0) {
    }

    public static void error(Throwable throwable0, SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() throws Exception {
    }

    @Override  // io.reactivex.internal.fuseable.QueueFuseable
    public int requestFusion(int v) {
    }

    public static EmptyDisposable valueOf(String s) {
    }

    public static EmptyDisposable[] values() {
    }
}

