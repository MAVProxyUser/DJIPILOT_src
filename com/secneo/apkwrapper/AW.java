package com.secneo.apkwrapper;

import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.content.Context;

public class AW extends Application {
    private static Application a;
    private static Application b;
    private static Boolean c;
    private static boolean d;
    public static String e;
    private static Context mC;

    static {
    }

    public static void a() {
    }

    @Override  // android.content.ContextWrapper
    protected void attachBaseContext(Context context0) {
    }

    public static void b() {
    }

    @Override  // android.content.ContextWrapper
    public Context getApplicationContext() {
        Context ex1 = AW.a;
        return ex1 == null ? super.getApplicationContext() : ex1;
    }

    @Override  // android.app.Application
    public void onCreate() {
    }

    @Override  // android.app.Application
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks0) {
    }
}

