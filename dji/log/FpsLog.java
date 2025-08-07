package dji.log;

import dji.midware.util.BackgroundLooper;
import java.util.concurrent.locks.ReentrantLock;

public class FpsLog {
    static class SingletonHolder {
        private static final FpsLog INSTANCE;

        static {
        }

        static FpsLog access$000() {
        }
    }

    private StringBuilder builder;
    private long lastTime;
    ReentrantLock lock;
    private Runnable logRunnable;

    private FpsLog() {
    }

    FpsLog(dji.log.FpsLog.1 fpsLog$10) {
    }

    static StringBuilder access$200(FpsLog fpsLog0) {
        return fpsLog0.builder;
    }

    static StringBuilder access$202(FpsLog fpsLog0, StringBuilder stringBuilder0) {
    }

    static Runnable access$300(FpsLog fpsLog0) {
    }

    public void d(String s) {
    }

    public static FpsLog getInstance() {
        return SingletonHolder.access$000();
    }

    class dji.log.FpsLog.1 implements Runnable {
        dji.log.FpsLog.1() {
            FpsLog.this = fpsLog0;
            super();
        }

        @Override
        public void run() {
            String s = FpsLog.access$200(FpsLog.this).toString();
            if(s != null && !s.isEmpty()) {
                StringBuilder stringBuilder0 = new StringBuilder();
                FpsLog.access$202(FpsLog.this, stringBuilder0);
                DJILogHelper.getInstance().LOGI("FpsLog", s, "FpsLog");
                BackgroundLooper.postDelayed(FpsLog.access$300(FpsLog.this), 1000L);
            }
        }
    }

}

