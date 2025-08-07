package dji.thirdparty.rx.android.plugins;

import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.functions.Action0;

public class RxAndroidSchedulersHook {
    private static final RxAndroidSchedulersHook DEFAULT_INSTANCE;

    static {
    }

    public static RxAndroidSchedulersHook getDefaultInstance() {
    }

    public Scheduler getMainThreadScheduler() {
    }

    public Action0 onSchedule(Action0 action00) {
        return action00;
    }
}

