package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

class CrashlyticsBackgroundWorker {
    private final ExecutorService executorService;
    private ThreadLocal isExecutorThread;
    private Task tail;
    private final Object tailLock;

    public CrashlyticsBackgroundWorker(ExecutorService executorService0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.1 implements Runnable {
            com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.1(CrashlyticsBackgroundWorker crashlyticsBackgroundWorker0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static ThreadLocal access$000(CrashlyticsBackgroundWorker crashlyticsBackgroundWorker0) {
    }

    public void checkRunningOnThread() {
    }

    public Executor getExecutor() {
    }

    private Task ignoreResult(Task task0) {
        com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.4 crashlyticsBackgroundWorker$40 = new Continuation() {
            @Override  // com.google.android.gms.tasks.Continuation
            public Object then(Task task0) throws Exception {
            }

            public Void then(Task task0) throws Exception {
            }
        };
        return task0.continueWith(this.executorService, crashlyticsBackgroundWorker$40);
    }

    private boolean isRunningOnThread() {
    }

    private Continuation newContinuation(Callable callable0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.3 implements Continuation {
            final Callable val$callable;

            com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.3(CrashlyticsBackgroundWorker crashlyticsBackgroundWorker0, Callable callable0) {
            }

            @Override  // com.google.android.gms.tasks.Continuation
            public Object then(Task task0) throws Exception {
            }
        }

    }

    Task submit(Runnable runnable0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.2 implements Callable {
            final Runnable val$runnable;

            com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker.2(CrashlyticsBackgroundWorker crashlyticsBackgroundWorker0, Runnable runnable0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    public Task submit(Callable callable0) {
    }

    public Task submitTask(Callable callable0) {
    }
}

