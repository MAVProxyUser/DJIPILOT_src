package dji.thirdparty.rx.internal.schedulers;

import dji.thirdparty.rx.internal.util.RxThreadFactory;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

public final class GenericScheduledExecutorService implements SchedulerLifecycle {
    public static final GenericScheduledExecutorService INSTANCE;
    private static final ScheduledExecutorService[] NONE;
    private static final ScheduledExecutorService SHUTDOWN;
    private static final RxThreadFactory THREAD_FACTORY;
    private static final String THREAD_NAME_PREFIX;
    private final AtomicReference executor;
    private static int roundRobin;

    static {
        GenericScheduledExecutorService.THREAD_FACTORY = new RxThreadFactory("RxScheduledExecutorPool-");
        GenericScheduledExecutorService.NONE = new ScheduledExecutorService[0];
        GenericScheduledExecutorService.SHUTDOWN = Executors.newScheduledThreadPool(0);
        GenericScheduledExecutorService.SHUTDOWN.shutdown();
        GenericScheduledExecutorService.INSTANCE = new GenericScheduledExecutorService();
    }

    public static ScheduledExecutorService getInstance() {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void shutdown() {
    }

    @Override  // dji.thirdparty.rx.internal.schedulers.SchedulerLifecycle
    public void start() {
    }
}

