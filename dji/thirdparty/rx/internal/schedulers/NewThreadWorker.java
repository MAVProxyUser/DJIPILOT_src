package dji.thirdparty.rx.internal.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.util.RxThreadFactory;
import dji.thirdparty.rx.internal.util.SubscriptionList;
import dji.thirdparty.rx.plugins.RxJavaPlugins;
import dji.thirdparty.rx.plugins.RxJavaSchedulersHook;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class NewThreadWorker extends Worker implements Subscription {
    private static final ConcurrentHashMap EXECUTORS;
    private static final String FREQUENCY_KEY;
    private static final AtomicReference PURGE;
    private static final String PURGE_FORCE_KEY;
    public static final int PURGE_FREQUENCY;
    private static final String PURGE_THREAD_PREFIX;
    private static final Object SET_REMOVE_ON_CANCEL_POLICY_METHOD_NOT_SUPPORTED;
    private static final boolean SHOULD_TRY_ENABLE_CANCEL_POLICY;
    private static volatile Object cachedSetRemoveOnCancelPolicyMethod;
    private final ScheduledExecutorService executor;
    volatile boolean isUnsubscribed;
    private final RxJavaSchedulersHook schedulersHook;

    static {
    }

    public NewThreadWorker(ThreadFactory threadFactory0) {
        ScheduledExecutorService scheduledExecutorService0 = Executors.newScheduledThreadPool(1, threadFactory0);
        if(!NewThreadWorker.tryEnableCancelPolicy(scheduledExecutorService0) && ((scheduledExecutorService0 instanceof ScheduledThreadPoolExecutor))) {
            NewThreadWorker.registerExecutor(((ScheduledThreadPoolExecutor)scheduledExecutorService0));
        }
        this.schedulersHook = RxJavaPlugins.getInstance().getSchedulersHook();
        this.executor = scheduledExecutorService0;
    }

    public static void deregisterExecutor(ScheduledExecutorService scheduledExecutorService0) {
    }

    static Method findSetRemoveOnCancelPolicyMethod(ScheduledExecutorService scheduledExecutorService0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    static void purgeExecutors() {
    }

    public static void registerExecutor(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0) {
        while(((ScheduledExecutorService)NewThreadWorker.PURGE.get()) == null) {
            ScheduledExecutorService scheduledExecutorService0 = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge-"));
            if(NewThreadWorker.PURGE.compareAndSet(null, scheduledExecutorService0)) {
                scheduledExecutorService0.scheduleAtFixedRate(new Runnable() {
                    @Override
                    public void run() {
                    }
                }, ((long)NewThreadWorker.PURGE_FREQUENCY), ((long)NewThreadWorker.PURGE_FREQUENCY), TimeUnit.MILLISECONDS);
            }
            else {
                scheduledExecutorService0.shutdownNow();
                continue;
            }
            break;
        }
        NewThreadWorker.EXECUTORS.putIfAbsent(scheduledThreadPoolExecutor0, scheduledThreadPoolExecutor0);
    }

    @Override  // dji.thirdparty.rx.Scheduler$Worker
    public Subscription schedule(Action0 action00) {
    }

    @Override  // dji.thirdparty.rx.Scheduler$Worker
    public Subscription schedule(Action0 action00, long v, TimeUnit timeUnit0) {
    }

    public ScheduledAction scheduleActual(Action0 action00, long v, TimeUnit timeUnit0) {
    }

    public ScheduledAction scheduleActual(Action0 action00, long v, TimeUnit timeUnit0, SubscriptionList subscriptionList0) {
    }

    public ScheduledAction scheduleActual(Action0 action00, long v, TimeUnit timeUnit0, CompositeSubscription compositeSubscription0) {
        ScheduledAction scheduledAction0 = new ScheduledAction(this.schedulersHook.onSchedule(action00), compositeSubscription0);
        compositeSubscription0.add(scheduledAction0);
        Future future0 = v <= 0L ? this.executor.submit(scheduledAction0) : this.executor.schedule(scheduledAction0, v, timeUnit0);
        scheduledAction0.add(future0);
        return scheduledAction0;
    }

    public static boolean tryEnableCancelPolicy(ScheduledExecutorService scheduledExecutorService0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }
}

