package com.hwangjr.rxbus.thread;

import android.os.Handler;
import java.util.concurrent.Executor;

public interface ThreadHandler {
    public static final ThreadHandler hVb;

    static {
    }

    Executor getExecutor();

    Handler getHandler();

    final class com.hwangjr.rxbus.thread.ThreadHandler.1 implements ThreadHandler {
        private Executor executor;
        private Handler handler;

        @Override  // com.hwangjr.rxbus.thread.ThreadHandler
        public Executor getExecutor() {
        }

        @Override  // com.hwangjr.rxbus.thread.ThreadHandler
        public Handler getHandler() {
        }
    }

}

