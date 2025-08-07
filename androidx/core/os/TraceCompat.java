package androidx.core.os;

import android.os.Build.VERSION;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

public final class TraceCompat {
    private static Method TA;
    private static final String TAG;
    private static Method TB;
    private static long Tx;
    private static Method Ty;
    private static Method Tz;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(s, ((long)v));
            return;
        }
        if(Build.VERSION.SDK_INT >= 18) {
            try {
                TraceCompat.TB.invoke(null, ((long)TraceCompat.Tx), s, v);
            }
            catch(Exception unused_ex) {
                Log.v("TraceCompat", "Unable to invoke traceCounter() via reflection.");
            }
            return;
        }
    }

    public static void beginAsyncSection(String s, int v) {
    }

    public static void beginSection(String s) {
        if(Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(s);
        }
    }

    public static void endAsyncSection(String s, int v) {
    }

    public static void endSection() {
    }

    public static boolean isEnabled() {
        if(Build.VERSION.SDK_INT >= 29) {
            return Trace.isEnabled();
        }
        if(Build.VERSION.SDK_INT >= 18) {
            try {
                return ((Boolean)TraceCompat.Ty.invoke(null, ((long)TraceCompat.Tx))).booleanValue();
            }
            catch(Exception unused_ex) {
                Log.v("TraceCompat", "Unable to invoke isTagEnabled() via reflection.");
            }
        }
        return false;
    }
}

