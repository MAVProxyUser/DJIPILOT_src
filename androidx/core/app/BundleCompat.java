package androidx.core.app;

import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class BundleCompat {
    static class BundleCompatBaseImpl {
        private static Method Ju;
        private static boolean Jv;
        private static Method Jw;
        private static boolean Jx;
        private static final String TAG;

        public static IBinder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s) {
            if(!BundleCompatBaseImpl.Jv) {
                try {
                    BundleCompatBaseImpl.Ju = Bundle.class.getMethod("getIBinder", String.class);
                    BundleCompatBaseImpl.Ju.setAccessible(true);
                }
                catch(NoSuchMethodException noSuchMethodException0) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve getIBinder method", noSuchMethodException0);
                    BundleCompatBaseImpl.Jv = true;
                    goto label_11;
                }
                BundleCompatBaseImpl.Jv = true;
            }
        label_11:
            Method method0 = BundleCompatBaseImpl.Ju;
            if(method0 != null) {
                try {
                    return (IBinder)method0.invoke(bundle0, s);
                }
                catch(IllegalArgumentException | IllegalAccessException | InvocationTargetException invocationTargetException0) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke getIBinder via reflection", invocationTargetException0);
                    BundleCompatBaseImpl.Ju = null;
                }
            }
            return null;
        }

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s, IBinder iBinder0) {
        }
    }

    public static IBinder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s, IBinder iBinder0) {
        if(Build.VERSION.SDK_INT >= 18) {
            bundle0.putBinder(s, iBinder0);
            return;
        }
        BundleCompatBaseImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle0, s, iBinder0);
    }
}

