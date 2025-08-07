package dji.sdksharedlib.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Executor;

public class DJISDKCacheThreadManager {
    static class SingletonHolder {
        private static DJISDKCacheThreadManager mqZ;

        static {
        }

        static DJISDKCacheThreadManager dXF() {
        }
    }

    private static final String TAG;
    private Handler elz;
    private static boolean jpW;
    private Handler jpX;
    private HandlerThread mqX;
    private Executor threadPool;

    static {
    }

    private DJISDKCacheThreadManager() {
    }

    DJISDKCacheThreadManager(dji.sdksharedlib.util.DJISDKCacheThreadManager.1 dJISDKCacheThreadManager$10) {
    }

    private void Wwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    private Runnable Wwwwwwwwwwwwwwwwww(Runnable runnable0) {
        return new Runnable(runnable0) {
            final DJISDKCacheThreadManager mqY;
            final Runnable val$r;

            @Override
            public void run() {
            }
        };
    }

    public static void Wwwwwwwwwwwwwwwwwww(Runnable runnable0) {
        DJISDKCacheThreadManager.getInstance().Wwwwwwwwwwwwwwwww(runnable0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, boolean z) {

        class dji.sdksharedlib.util.DJISDKCacheThreadManager.2 implements Runnable {
            final DJISDKCacheThreadManager mqY;
            final Runnable val$r;

            dji.sdksharedlib.util.DJISDKCacheThreadManager.2(DJISDKCacheThreadManager dJISDKCacheThreadManager0, Runnable runnable0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, boolean z) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheThreadManager dJISDKCacheThreadManager0, Runnable runnable0) {
        return dJISDKCacheThreadManager0.Wwwwwwwwwwwwwwwwww(runnable0);
    }

    static Executor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheThreadManager dJISDKCacheThreadManager0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, boolean z) {
    }

    public static Looper dXD() {
    }

    public Looper dXE() {
        return this.mqX.getLooper();
    }

    public static DJISDKCacheThreadManager getInstance() {
    }

    public static void pK(boolean z) {
        DJISDKCacheThreadManager.jpW = z;
    }
}

