package dji.thirdparty.rx.plugins;

import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.functions.Action0;

public class RxJavaSchedulersHook {
    private static final RxJavaSchedulersHook DEFAULT_INSTANCE;

    static {
    }

    public Scheduler getComputationScheduler() {
    }

    public static RxJavaSchedulersHook getDefaultInstance() {
    }

    public Scheduler getIOScheduler() {
    }

    public Scheduler getNewThreadScheduler() {
        return null;
    }

    public Action0 onSchedule(Action0 action00) {
    }
}

