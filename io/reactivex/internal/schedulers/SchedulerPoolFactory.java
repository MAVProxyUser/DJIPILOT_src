package io.reactivex.internal.schedulers;

import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SchedulerPoolFactory {
    static final class PurgeProperties {
        boolean noj;
        int nok;

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Properties properties0) {
            this.noj = properties0.containsKey("rx2.purge-enabled") ? Boolean.parseBoolean(properties0.getProperty("rx2.purge-enabled")) : true;
            if((this.noj) && (properties0.containsKey("rx2.purge-period-seconds"))) {
                try {
                    this.nok = Integer.parseInt(properties0.getProperty("rx2.purge-period-seconds"));
                }
                catch(NumberFormatException unused_ex) {
                    this.nok = 1;
                }
                return;
            }
            this.nok = 1;
        }
    }

    static final class ScheduledTask implements Runnable {
        @Override
        public void run() {
        }
    }

    static final Map POOLS;
    public static final boolean PURGE_ENABLED;
    static final String PURGE_ENABLED_KEY;
    public static final int PURGE_PERIOD_SECONDS;
    static final String PURGE_PERIOD_SECONDS_KEY;
    static final AtomicReference PURGE_THREAD;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ScheduledExecutorService scheduledExecutorService0) {
        if((z) && ((scheduledExecutorService0 instanceof ScheduledThreadPoolExecutor))) {
            SchedulerPoolFactory.POOLS.put(((ScheduledThreadPoolExecutor)scheduledExecutorService0), scheduledExecutorService0);
        }
    }

    public static ScheduledExecutorService create(ThreadFactory threadFactory0) {
    }

    public static void shutdown() {
    }

    public static void start() {
    }

    static void wZ(boolean z) {
        if(z) {
            while(true) {
                if(((ScheduledExecutorService)SchedulerPoolFactory.PURGE_THREAD.get()) != null) {
                    return;
                }
                ScheduledExecutorService scheduledExecutorService0 = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
                if(SchedulerPoolFactory.PURGE_THREAD.compareAndSet(null, scheduledExecutorService0)) {
                    scheduledExecutorService0.scheduleAtFixedRate(new ScheduledTask(), ((long)SchedulerPoolFactory.PURGE_PERIOD_SECONDS), ((long)SchedulerPoolFactory.PURGE_PERIOD_SECONDS), TimeUnit.SECONDS);
                    return;
                }
                scheduledExecutorService0.shutdownNow();
            }
        }
    }
}

