package dji.thirdparty.io.reactivex.internal.disposables;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueDisposable;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EmptyDisposable extends Enum implements QueueDisposable {
    private static final EmptyDisposable[] $VALUES;
    public static final enum EmptyDisposable INSTANCE;
    public static final enum EmptyDisposable NEVER;

    static {
        EmptyDisposable.INSTANCE = new EmptyDisposable("INSTANCE", 0);
        EmptyDisposable.NEVER = new EmptyDisposable("NEVER", 1);
        EmptyDisposable.$VALUES = new EmptyDisposable[]{EmptyDisposable.INSTANCE, EmptyDisposable.NEVER};
    }

    private EmptyDisposable(String s, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    public static void complete(CompletableObserver completableObserver0) {
    }

    public static void complete(MaybeObserver maybeObserver0) {
        maybeObserver0.onSubscribe(EmptyDisposable.INSTANCE);
        maybeObserver0.onComplete();
    }

    public static void complete(Observer observer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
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

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object object0, Object object1) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() throws Exception {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
    public int requestFusion(int v) {
        return v & 2;
    }

    public static EmptyDisposable valueOf(String s) {
    }

    public static EmptyDisposable[] values() {
    }
}

