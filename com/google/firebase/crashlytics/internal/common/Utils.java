package com.google.firebase.crashlytics.internal.common;

import android.os.Looper;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class Utils {
    private static final FilenameFilter ALL_FILES_FILTER;
    private static final ExecutorService TASK_CONTINUATION_EXECUTOR_SERVICE;

    static {
        Utils.ALL_FILES_FILTER = new FilenameFilter() {
            @Override
            public boolean accept(File file0, String s) {
            }
        };
        Utils.TASK_CONTINUATION_EXECUTOR_SERVICE = ExecutorUtils.buildSingleThreadExecutorService("awaitEvenIfOnMainThread task continuation executor");
    }

    public static Object awaitEvenIfOnMainThread(Task task0) throws InterruptedException, TimeoutException {
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        com.google.firebase.crashlytics.internal.common.Utils.4 utils$40 = new Continuation(countDownLatch0) {
            final CountDownLatch val$latch;

            @Override  // com.google.android.gms.tasks.Continuation
            public Object then(Task task0) throws Exception {
            }
        };
        task0.continueWith(Utils.TASK_CONTINUATION_EXECUTOR_SERVICE, utils$40);
        if(Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch0.await(4L, TimeUnit.SECONDS);
        }
        else {
            countDownLatch0.await();
        }
        if(task0.isComplete()) {
            return task0.getResult();
        }
        throw new TimeoutException();
    }

    public static Task callTask(Executor executor0, Callable callable0) {

        class com.google.firebase.crashlytics.internal.common.Utils.3 implements Runnable {
            final Callable val$callable;
            final TaskCompletionSource val$tcs;

            com.google.firebase.crashlytics.internal.common.Utils.3(Callable callable0, TaskCompletionSource taskCompletionSource0) {
            }

            @Override
            public void run() {

                class com.google.firebase.crashlytics.internal.common.Utils.3.1 implements Continuation {
                    com.google.firebase.crashlytics.internal.common.Utils.3.1(com.google.firebase.crashlytics.internal.common.Utils.3 utils$30) {
                    }

                    @Override  // com.google.android.gms.tasks.Continuation
                    public Object then(Task task0) throws Exception {
                    }

                    public Void then(Task task0) throws Exception {
                    }
                }

            }
        }

    }

    static int capFileCount(File file0, int v, Comparator comparator0) {
    }

    static int capFileCount(File file0, FilenameFilter filenameFilter0, int v, Comparator comparator0) {
    }

    static int capFileCount(List list0, int v, Comparator comparator0) {
        int v1 = list0.size();
        Collections.sort(list0, comparator0);
        for(Object object0: list0) {
            if(v1 <= v) {
                return v1;
            }
            Utils.recursiveDelete(((File)object0));
            --v1;
        }
        return v1;
    }

    static int capSessionCount(File file0, File file1, int v, Comparator comparator0) {
    }

    public static Task race(Task task0, Task task1) {

        class com.google.firebase.crashlytics.internal.common.Utils.2 implements Continuation {
            final TaskCompletionSource val$result;

            com.google.firebase.crashlytics.internal.common.Utils.2(TaskCompletionSource taskCompletionSource0) {
            }

            @Override  // com.google.android.gms.tasks.Continuation
            public Object then(Task task0) throws Exception {
            }

            public Void then(Task task0) throws Exception {
            }
        }

    }

    private static void recursiveDelete(File file0) {
    }
}

