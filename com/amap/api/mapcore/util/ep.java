package com.amap.api.mapcore.util;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;

public class ep {
    private BlockingQueue a;
    private ExecutorService b;
    private static volatile ep c;

    public static ep a() {
    }

    public void a(Runnable runnable0) {
        ExecutorService executorService0 = this.b;
        if(executorService0 != null) {
            try {
                executorService0.execute(runnable0);
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
            return;
        }
    }

    public static void b() {
    }
}

