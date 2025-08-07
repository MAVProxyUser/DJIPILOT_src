package com.amazonaws.internal;

import com.amazonaws.async.Callback;

public abstract class ReturningRunnable {
    private final String operationDescription;

    public ReturningRunnable() {
    }

    public ReturningRunnable(String s) {
    }

    static String access$000(ReturningRunnable returningRunnable0) {
        return returningRunnable0.operationDescription;
    }

    public void async(Callback callback0) {

        class com.amazonaws.internal.ReturningRunnable.1 implements Runnable {
            final Callback val$callback;

            com.amazonaws.internal.ReturningRunnable.1(ReturningRunnable returningRunnable0, Callback callback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public Object await() throws Exception {
        return this.run();
    }

    public abstract Object run() throws Exception;
}

