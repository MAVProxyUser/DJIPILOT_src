package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;

public final class ScheduledDirectTask extends AbstractDirectTask implements Callable {
    private static final long serialVersionUID;

    public ScheduledDirectTask(Runnable runnable0) {
    }

    @Override
    public Object call() throws Exception {
    }

    public Void call() throws Exception {
    }

    @Override  // io.reactivex.internal.schedulers.AbstractDirectTask
    public Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }
}

