package androidx.core.view;

import android.content.Context;
import android.os.Build.VERSION;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

public final class ViewConfigurationCompat {
    private static final String TAG;
    private static Method YD;

    static {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration viewConfiguration0, Context context0) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration viewConfiguration0, Context context0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration viewConfiguration0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration viewConfiguration0, Context context0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration viewConfiguration0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration viewConfiguration0, Context context0) {
        return Build.VERSION.SDK_INT < 26 ? ViewConfigurationCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewConfiguration0, context0) : viewConfiguration0.getScaledHorizontalScrollFactor();
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration viewConfiguration0) {
    }
}

