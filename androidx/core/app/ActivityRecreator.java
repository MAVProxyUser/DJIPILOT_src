package androidx.core.app;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class ActivityRecreator {
    static final class LifecycleCheckCallbacks implements Application.ActivityLifecycleCallbacks {
        Object Jr;
        private boolean Js;
        private Activity mActivity;
        private boolean mDestroyed;
        private boolean mStarted;

        LifecycleCheckCallbacks(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity0, Bundle bundle0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity0) {
        }
    }

    protected static final Class Jh;
    protected static final Field Ji;
    protected static final Field Jj;
    protected static final Method Jk;
    protected static final Method Jl;
    protected static final Method Jm;
    private static final String LOG_TAG;
    private static final Handler mainHandler;

    static {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {

        class androidx.core.app.ActivityRecreator.1 implements Runnable {
            final LifecycleCheckCallbacks Jn;
            final Object Jo;

            androidx.core.app.ActivityRecreator.1(LifecycleCheckCallbacks activityRecreator$LifecycleCheckCallbacks0, Object object0) {
            }

            @Override
            public void run() {
            }
        }


        class androidx.core.app.ActivityRecreator.2 implements Runnable {
            final LifecycleCheckCallbacks Jn;
            final Application Jp;

            androidx.core.app.ActivityRecreator.2(Application application0, LifecycleCheckCallbacks activityRecreator$LifecycleCheckCallbacks0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) {
    }

    private static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) {
    }

    private static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) {
        if(class0 == null) {
            return null;
        }
        try {
            Method method0 = class0.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            method0.setAccessible(true);
            return method0;
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    protected static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Activity activity0) {

        class androidx.core.app.ActivityRecreator.3 implements Runnable {
            final Object Jo;
            final Object Jq;

            androidx.core.app.ActivityRecreator.3(Object object0, Object object1) {
            }

            @Override
            public void run() {
            }
        }

    }

    private static boolean ew() {
    }

    private static Field ex() {
    }

    private static Field ey() {
    }

    private static Class ez() {
    }
}

