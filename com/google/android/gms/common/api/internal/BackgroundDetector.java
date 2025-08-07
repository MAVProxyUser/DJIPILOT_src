package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public final class BackgroundDetector implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public interface BackgroundStateChangeListener {
        void onBackgroundStateChanged(boolean arg1);
    }

    private static final BackgroundDetector zzat;
    private final AtomicBoolean zzau;
    private final AtomicBoolean zzav;
    private final ArrayList zzaw;
    private boolean zzax;

    static {
        BackgroundDetector.zzat = new BackgroundDetector();
    }

    public final void addListener(BackgroundStateChangeListener backgroundDetector$BackgroundStateChangeListener0) {
        BackgroundDetector backgroundDetector0 = BackgroundDetector.zzat;
        synchronized(backgroundDetector0) {
            this.zzaw.add(backgroundDetector$BackgroundStateChangeListener0);
            return;
        }
    }

    public static BackgroundDetector getInstance() {
        return BackgroundDetector.zzat;
    }

    public static void initialize(Application application0) {
    }

    public final boolean isInBackground() {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity0, Bundle bundle0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity0) {
    }

    private final void onBackgroundStateChanged(boolean z) {
    }

    @Override  // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override  // android.content.ComponentCallbacks2
    public final void onTrimMemory(int v) {
    }

    public final boolean readCurrentStateIfPossible(boolean z) {
    }
}

