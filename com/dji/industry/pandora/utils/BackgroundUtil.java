package com.dji.industry.pandora.utils;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;

public class BackgroundUtil {
    static class SingletonHolder {
        private static final BackgroundUtil crd;

        static {
            SingletonHolder.crd = new BackgroundUtil();
        }

        static BackgroundUtil TL() {
        }
    }

    Application.ActivityLifecycleCallbacks cgc;
    private int cqZ;
    private volatile boolean cra;

    public BackgroundUtil() {
        this.cqZ = 0;
        this.cra = false;
        this.cgc = new Application.ActivityLifecycleCallbacks() {
            final BackgroundUtil crb;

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
                BackgroundUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.crb);
                BackgroundUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.crb);
            }
        };
    }

    public boolean TI() {
        return this.cra;
    }

    private void TJ() {
    }

    public Application.ActivityLifecycleCallbacks TK() {
        return this.cgc;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackgroundUtil backgroundUtil0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackgroundUtil backgroundUtil0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackgroundUtil backgroundUtil0) {
    }

    public static BackgroundUtil getInstance() {
    }
}

