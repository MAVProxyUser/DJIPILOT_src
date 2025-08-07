package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;

public final class SchedulerPoolFactory {
    static final Map POOLS;
    public static final boolean PURGE_ENABLED;
    static final String PURGE_ENABLED_KEY;
    public static final int PURGE_PERIOD_SECONDS;
    static final String PURGE_PERIOD_SECONDS_KEY;
    static final AtomicReference PURGE_THREAD;

    static {
    }

    public static ScheduledExecutorService create(ThreadFactory threadFactory0) {
        ScheduledExecutorService scheduledExecutorService0 = Executors.newScheduledThreadPool(1, threadFactory0);
        if((scheduledExecutorService0 instanceof ScheduledThreadPoolExecutor)) {
            SchedulerPoolFactory.POOLS.put(((ScheduledThreadPoolExecutor)scheduledExecutorService0), scheduledExecutorService0);
        }
        return scheduledExecutorService0;
    }

    public static void shutdown() {
    }

    public static void start() {

        final class dji.thirdparty.io.reactivex.internal.schedulers.SchedulerPoolFactory.1 implements Runnable {
            dji.thirdparty.io.reactivex.internal.schedulers.SchedulerPoolFactory.1() {
                super();
            }

            @Override
            public void run() {
                try {
                    for(Object object0: new ArrayList(SchedulerPoolFactory.POOLS.keySet())) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0 = (ScheduledThreadPoolExecutor)object0;
                        if(scheduledThreadPoolExecutor0.isShutdown()) {
                            SchedulerPoolFactory.POOLS.remove(scheduledThreadPoolExecutor0);
                            continue;
                        }
                        scheduledThreadPoolExecutor0.purge();
                    }
                }
                catch(Throwable throwable0) {
                    RxJavaPlugins.onError(throwable0);
                }
            }
        }

    }
}

