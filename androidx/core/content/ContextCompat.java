package androidx.core.content;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Executor;

public class ContextCompat {
    static final class LegacyServiceMapHolder {
        static final HashMap Pz;

        static {
        }
    }

    static class MainHandlerExecutor implements Executor {
        private final Handler mHandler;

        MainHandlerExecutor(Handler handler0) {
        }

        @Override
        public void execute(Runnable runnable0) {
        }
    }

    private static TypedValue Py;
    private static final String TAG;
    private static final Object sLock;

    static {
    }

    public static Executor Wwwwwwwww(Context context0) {
        return Build.VERSION.SDK_INT >= 28 ? context0.getMainExecutor() : new MainHandlerExecutor(new Handler(context0.getMainLooper()));
    }

    public static boolean Wwwwwwwwww(Context context0) {
    }

    public static Context Wwwwwwwwwww(Context context0) {
    }

    public static File Wwwwwwwwwwww(Context context0) {
    }

    public static File Wwwwwwwwwwwww(Context context0) {
    }

    public static File[] Wwwwwwwwwwwwww(Context context0) {
    }

    public static File[] Wwwwwwwwwwwwwww(Context context0) {
    }

    public static File Wwwwwwwwwwwwwwww(Context context0) {
    }

    public static int Wwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Class class0) {
    }

    public static File[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
        return Build.VERSION.SDK_INT < 23 ? context0.getResources().getColorStateList(v) : context0.getColorStateList(v);
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Class class0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Intent intent0) {
    }

    private static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Intent[] arr_intent) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Intent[] arr_intent, Bundle bundle0) {
    }

    public static void startActivity(Context context0, Intent intent0, Bundle bundle0) {
    }
}

