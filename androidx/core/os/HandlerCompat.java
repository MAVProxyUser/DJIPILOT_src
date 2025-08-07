package androidx.core.os;

import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;

public final class HandlerCompat {
    private static final String TAG;

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Handler handler0, Runnable runnable0, Object object0, long v) {
    }

    public static Handler createAsync(Looper looper0) {
        if(Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper0);
        }
        if(Build.VERSION.SDK_INT >= 16) {
            try {
                return (Handler)Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper0, null, Boolean.valueOf(true));
            }
            catch(IllegalAccessException | InstantiationException | NoSuchMethodException unused_ex) {
                Log.v("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor");
                return new Handler(looper0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                Throwable throwable0 = invocationTargetException0.getCause();
                if(!(throwable0 instanceof RuntimeException)) {
                    if((throwable0 instanceof Error)) {
                        throw (Error)throwable0;
                    }
                    throw new RuntimeException(throwable0);
                }
                throw (RuntimeException)throwable0;
            }
        }
        return new Handler(looper0);
    }

    public static Handler createAsync(Looper looper0, Handler.Callback handler$Callback0) {
    }
}

