package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.internal.schedulers.GenericScheduledExecutorService;
import dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle;
import dji.thirdparty.rx.internal.util.RxRingBuffer;
import java.util.concurrent.Executor;

public final class Schedulers {
    private static final Schedulers INSTANCE;
    private final Scheduler computationScheduler;
    private final Scheduler ioScheduler;
    private final Scheduler newThreadScheduler;

    static {
    }

    public static Scheduler computation() {
        return Schedulers.INSTANCE.computationScheduler;
    }

    public static Scheduler from(Executor executor0) {
    }

    public static Scheduler immediate() {
    }

    public static Scheduler io() {
    }

    public static Scheduler newThread() {
    }

    public static void shutdown() {
        Schedulers schedulers0 = Schedulers.INSTANCE;
        synchronized(schedulers0) {
            if((schedulers0.computationScheduler instanceof SchedulerLifecycle)) {
                ((SchedulerLifecycle)schedulers0.computationScheduler).shutdown();
            }
            if((schedulers0.ioScheduler instanceof SchedulerLifecycle)) {
                ((SchedulerLifecycle)schedulers0.ioScheduler).shutdown();
            }
            if((schedulers0.newThreadScheduler instanceof SchedulerLifecycle)) {
                ((SchedulerLifecycle)schedulers0.newThreadScheduler).shutdown();
            }
            GenericScheduledExecutorService.INSTANCE.shutdown();
            RxRingBuffer.SPSC_POOL.shutdown();
            RxRingBuffer.SPMC_POOL.shutdown();
            return;
        }
    }

    static void start() {
    }

    public static TestScheduler test() {
    }

    public static Scheduler trampoline() {
    }
}

