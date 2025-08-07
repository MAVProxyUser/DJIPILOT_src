package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DisposableHelper extends Enum implements Disposable {
    public static final enum DisposableHelper DISPOSED;
    private static final DisposableHelper[] nhZ;

    static {
    }

    private DisposableHelper(String s, int v) {
    }

    public static boolean dispose(AtomicReference atomicReference0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public static boolean isDisposed(Disposable disposable0) {
        return disposable0 == DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public static boolean replace(AtomicReference atomicReference0, Disposable disposable0) {
    }

    public static void reportDisposableSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference atomicReference0, Disposable disposable0) {
    }

    public static boolean setOnce(AtomicReference atomicReference0, Disposable disposable0) {
    }

    public static boolean trySet(AtomicReference atomicReference0, Disposable disposable0) {
    }

    public static boolean validate(Disposable disposable0, Disposable disposable1) {
        if(disposable1 == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if(disposable0 != null) {
            disposable1.dispose();
            DisposableHelper.reportDisposableSet();
            return false;
        }
        return true;
    }

    public static DisposableHelper valueOf(String s) {
    }

    public static DisposableHelper[] values() {
    }
}

