package io.reactivex.internal.schedulers;

import io.reactivex.plugins.RxJavaPlugins;

public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    private static final long serialVersionUID;

    public ScheduledDirectPeriodicTask(Runnable runnable0) {
    }

    @Override  // io.reactivex.internal.schedulers.AbstractDirectTask
    public Runnable getWrappedRunnable() {
    }

    @Override
    public void run() {
        this.runner = Thread.currentThread();
        try {
            this.runnable.run();
            this.runner = null;
        }
        catch(Throwable throwable0) {
            this.runner = null;
            this.lazySet(ScheduledDirectPeriodicTask.nny);
            RxJavaPlugins.onError(throwable0);
        }
    }
}

