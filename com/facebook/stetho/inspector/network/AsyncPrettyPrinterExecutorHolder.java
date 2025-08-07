package com.facebook.stetho.inspector.network;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

final class AsyncPrettyPrinterExecutorHolder {
    private static ExecutorService sExecutorService;

    public static void ensureInitialized() {
        if(AsyncPrettyPrinterExecutorHolder.sExecutorService == null) {
            AsyncPrettyPrinterExecutorHolder.sExecutorService = Executors.newCachedThreadPool();
        }
    }

    public static ExecutorService getExecutorService() {
    }

    public static void shutdown() {
    }
}

