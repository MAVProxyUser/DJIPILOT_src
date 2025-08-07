package org.greenrobot.eventbus;

final class BackgroundPoster implements Runnable {
    private final EventBus eventBus;
    private volatile boolean executorRunning;
    private final PendingPostQueue queue;

    BackgroundPoster(EventBus eventBus0) {
    }

    public void enqueue(Subscription subscription0, Object object0) {
    }

    @Override
    public void run() {
    }
}

