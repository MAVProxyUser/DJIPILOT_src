package dji.thirdparty.rx.android.plugins;

import java.util.concurrent.atomic.AtomicReference;

public final class RxAndroidPlugins {
    private static final RxAndroidPlugins INSTANCE;
    private final AtomicReference schedulersHook;

    static {
    }

    public static RxAndroidPlugins getInstance() {
        return RxAndroidPlugins.INSTANCE;
    }

    public RxAndroidSchedulersHook getSchedulersHook() {
    }

    public void registerSchedulersHook(RxAndroidSchedulersHook rxAndroidSchedulersHook0) {
        if(this.schedulersHook.compareAndSet(null, rxAndroidSchedulersHook0)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.schedulersHook.get());
    }

    public void reset() {
    }
}

