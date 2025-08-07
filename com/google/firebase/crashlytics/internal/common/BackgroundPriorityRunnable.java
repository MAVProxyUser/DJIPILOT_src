package com.google.firebase.crashlytics.internal.common;

public abstract class BackgroundPriorityRunnable implements Runnable {
    protected abstract void onRun();

    @Override
    public final void run() {
    }
}

