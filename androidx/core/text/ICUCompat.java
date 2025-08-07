package androidx.core.text;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

public final class ICUCompat {
    private static final String TAG;
    private static Method UU;
    private static Method UV;

    static {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
    }

    private static String getScript(String s) {
        try {
            return ICUCompat.UU != null ? ((String)ICUCompat.UU.invoke(null, s)) : null;
        }
        catch(IllegalAccessException illegalAccessException0) {
            Log.w("ICUCompat", illegalAccessException0);
            return null;
        }
        catch(InvocationTargetException invocationTargetException0) {
        }
        Log.w("ICUCompat", invocationTargetException0);
        return null;
    }
}

