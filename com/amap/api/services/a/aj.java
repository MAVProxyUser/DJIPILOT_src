package com.amap.api.services.a;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;

public class aj {
    private BlockingQueue a;
    private ExecutorService b;
    private static volatile aj c;

    public static aj a() {
    }

    public void a(Runnable runnable0) {
    }

    public static void b() {
        if(aj.c != null) {
            Class class0 = aj.class;
            synchronized(class0) {
                if(aj.c != null) {
                    aj.c.b.shutdownNow();
                    aj.c.b = null;
                    aj.c = null;
                }
                return;
            }
        }
    }
}

