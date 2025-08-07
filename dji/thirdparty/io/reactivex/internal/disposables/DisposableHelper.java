package dji.thirdparty.io.reactivex.internal.disposables;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DisposableHelper extends Enum implements Disposable {
    private static final DisposableHelper[] $VALUES;
    public static final enum DisposableHelper DISPOSED;

    static {
    }

    private DisposableHelper(String s, int v) {
    }

    public static boolean dispose(AtomicReference atomicReference0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public static boolean isDisposed(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public static boolean replace(AtomicReference atomicReference0, Disposable disposable0) {
    }

    public static void reportDisposableSet() {
    }

    public static boolean set(AtomicReference atomicReference0, Disposable disposable0) {
        Disposable disposable1;
        do {
            disposable1 = (Disposable)atomicReference0.get();
            if(disposable1 == DisposableHelper.DISPOSED) {
                if(disposable0 != null) {
                    disposable0.dispose();
                }
                return false;
            }
        }
        while(!atomicReference0.compareAndSet(disposable1, disposable0));
        if(disposable1 != null) {
            disposable1.dispose();
        }
        return true;
    }

    public static boolean setOnce(AtomicReference atomicReference0, Disposable disposable0) {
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

