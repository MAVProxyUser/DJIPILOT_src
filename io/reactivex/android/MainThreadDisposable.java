package io.reactivex.android;

import android.os.Looper;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class MainThreadDisposable implements Disposable {
    private final AtomicBoolean unsubscribed;

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {

        class io.reactivex.android.MainThreadDisposable.1 implements Runnable {
            final MainThreadDisposable nhR;

            io.reactivex.android.MainThreadDisposable.1() {
                MainThreadDisposable.this = mainThreadDisposable0;
                super();
            }

            @Override
            public void run() {
                MainThreadDisposable.this.onDispose();
            }
        }

    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.unsubscribed.get();
    }

    protected abstract void onDispose();

    public static void verifyMainThread() {
        if(Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName());
    }
}

