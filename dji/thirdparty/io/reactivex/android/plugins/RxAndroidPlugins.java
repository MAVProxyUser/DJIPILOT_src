package dji.thirdparty.io.reactivex.android.plugins;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.functions.Function;
import java.util.concurrent.Callable;

public final class RxAndroidPlugins {
    private static volatile Function onInitMainThreadHandler;
    private static volatile Function onMainThreadHandler;

    static Object apply(Function function0, Object object0) {
    }

    static Scheduler applyRequireNonNull(Function function0, Callable callable0) {
    }

    static Scheduler callRequireNonNull(Callable callable0) {
    }

    public static Scheduler initMainThreadScheduler(Callable callable0) {
        if(callable0 != null) {
            return RxAndroidPlugins.onInitMainThreadHandler == null ? RxAndroidPlugins.callRequireNonNull(callable0) : RxAndroidPlugins.applyRequireNonNull(RxAndroidPlugins.onInitMainThreadHandler, callable0);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static Scheduler onMainThreadScheduler(Scheduler scheduler0) {
    }

    public static void reset() {
    }

    public static void setInitMainThreadSchedulerHandler(Function function0) {
    }

    public static void setMainThreadSchedulerHandler(Function function0) {
    }
}

