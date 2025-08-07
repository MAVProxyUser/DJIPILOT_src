package dji.thirdparty.io.reactivex.android;

import android.os.Looper;
import dji.thirdparty.io.reactivex.android.schedulers.AndroidSchedulers;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class MainThreadDisposable implements Disposable {
    private final AtomicBoolean unsubscribed;

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
        if(this.unsubscribed.compareAndSet(false, true)) {
            if(Looper.myLooper() == Looper.getMainLooper()) {
                this.onDispose();
                return;
            }
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() {
                {
                    MainThreadDisposable.this = mainThreadDisposable0;
                    super();
                }

                @Override
                public void run() {
                }
            });
        }
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected abstract void onDispose();

    public static void verifyMainThread() {
    }
}

