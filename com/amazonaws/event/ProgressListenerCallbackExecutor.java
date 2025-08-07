package com.amazonaws.event;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;

public class ProgressListenerCallbackExecutor {
    static ExecutorService executor;
    private final ProgressListener listener;

    static {
        ProgressListenerCallbackExecutor.executor = ProgressListenerCallbackExecutor.createNewExecutorService();
    }

    public ProgressListenerCallbackExecutor() {
    }

    public ProgressListenerCallbackExecutor(ProgressListener progressListener0) {
        this.listener = progressListener0;
    }

    static ProgressListener access$000(ProgressListenerCallbackExecutor progressListenerCallbackExecutor0) {
    }

    static ExecutorService createNewExecutorService() {

        final class com.amazonaws.event.ProgressListenerCallbackExecutor.3 implements ThreadFactory {
            @Override
            public Thread newThread(Runnable runnable0) {
            }
        }

    }

    public static ExecutorService getExecutorService() {
    }

    protected ProgressListener getListener() {
    }

    public static Future progressChanged(ProgressListener progressListener0, ProgressEvent progressEvent0) {

        final class com.amazonaws.event.ProgressListenerCallbackExecutor.1 implements Runnable {
            final ProgressListener val$listener;
            final ProgressEvent val$progressEvent;

            com.amazonaws.event.ProgressListenerCallbackExecutor.1(ProgressListener progressListener0, ProgressEvent progressEvent0) {
                this.val$listener = progressListener0;
                this.val$progressEvent = progressEvent0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void progressChanged(ProgressEvent progressEvent0) {

        class com.amazonaws.event.ProgressListenerCallbackExecutor.2 implements Runnable {
            final ProgressEvent val$progressEvent;

            com.amazonaws.event.ProgressListenerCallbackExecutor.2(ProgressListenerCallbackExecutor progressListenerCallbackExecutor0, ProgressEvent progressEvent0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static ProgressListenerCallbackExecutor wrapListener(ProgressListener progressListener0) {
    }
}

