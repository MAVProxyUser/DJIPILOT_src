package dji.thirdparty.rx.android.schedulers;

import android.os.Handler;
import android.os.Looper;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.android.plugins.RxAndroidPlugins;

public final class AndroidSchedulers {
    static class MainThreadSchedulerHolder {
        static final Scheduler MAIN_THREAD_SCHEDULER;

        static {
            MainThreadSchedulerHolder.MAIN_THREAD_SCHEDULER = new HandlerScheduler(new Handler(Looper.getMainLooper()));
        }
    }

    public static Scheduler mainThread() {
        Scheduler scheduler0 = RxAndroidPlugins.getInstance().getSchedulersHook().getMainThreadScheduler();
        return scheduler0 == null ? MainThreadSchedulerHolder.MAIN_THREAD_SCHEDULER : scheduler0;
    }
}

