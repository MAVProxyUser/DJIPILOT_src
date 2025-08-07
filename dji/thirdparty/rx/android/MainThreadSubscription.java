package dji.thirdparty.rx.android;

import android.os.Looper;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.thirdparty.rx.functions.Action0;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class MainThreadSubscription implements Subscription {
    private final AtomicBoolean unsubscribed;

    @Override  // dji.thirdparty.rx.Subscription
    public final boolean isUnsubscribed() {
    }

    protected abstract void onUnsubscribe();

    @Override  // dji.thirdparty.rx.Subscription
    public final void unsubscribe() {
        if(this.unsubscribed.compareAndSet(false, true)) {
            if(Looper.myLooper() == Looper.getMainLooper()) {
                this.onUnsubscribe();
                return;
            }
            AndroidSchedulers.mainThread().createWorker().schedule(new Action0() {
                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                    MainThreadSubscription.this.onUnsubscribe();
                }
            });
        }
    }

    public static void verifyMainThread() {
    }
}

