package dji.midware.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

public class BackgroundLooper {
    public Handler handler;
    public HandlerThread handlerThread;
    private static volatile BackgroundLooper lpH;

    public static void Wwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
        BackgroundLooper.dIV().handler.removeCallbacks(runnable0);
    }

    public static BackgroundLooper dIV() {
        if(BackgroundLooper.lpH == null) {
            Class class0 = BackgroundLooper.class;
            synchronized(class0) {
                if(BackgroundLooper.lpH == null) {
                    BackgroundLooper.lpH = new BackgroundLooper();
                }
                return BackgroundLooper.lpH;
            }
        }
        return BackgroundLooper.lpH;
    }

    public static Looper getLooper() {
    }

    public static void post(Runnable runnable0) {
    }

    public static void postDelayed(Runnable runnable0, long v) {
    }
}

