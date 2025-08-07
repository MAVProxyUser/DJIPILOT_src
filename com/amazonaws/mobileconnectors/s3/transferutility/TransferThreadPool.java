package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.logging.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class TransferThreadPool {
    private static final Log LOGGER;
    private static final int WAIT_TIME;
    private static ExecutorService executorMainTask;
    private static ExecutorService executorPartTask;

    static {
    }

    private static ExecutorService buildExecutor(int v) {
    }

    public static void closeThreadPool() {
    }

    static void init(int v) {
    }

    private static void shutdown(ExecutorService executorService0) {
    }

    public static Future submitTask(Callable callable0) {
    }
}

