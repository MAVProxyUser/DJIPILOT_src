package dji.midware.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

public class MidwareBackgroundLooper {
    public Handler handler;
    public HandlerThread handlerThread;
    private static volatile MidwareBackgroundLooper lqv;

    public static void Wwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    public static MidwareBackgroundLooper dJk() {
        if(MidwareBackgroundLooper.lqv == null) {
            Class class0 = MidwareBackgroundLooper.class;
            synchronized(class0) {
                if(MidwareBackgroundLooper.lqv == null) {
                    MidwareBackgroundLooper.lqv = new MidwareBackgroundLooper();
                }
                return MidwareBackgroundLooper.lqv;
            }
        }
        return MidwareBackgroundLooper.lqv;
    }

    public static Looper getLooper() {
    }

    public static void post(Runnable runnable0) {
        MidwareBackgroundLooper.dJk().handler.post(runnable0);
    }

    public static void postDelayed(Runnable runnable0, long v) {
        MidwareBackgroundLooper.dJk().handler.postDelayed(runnable0, v);
    }
}

