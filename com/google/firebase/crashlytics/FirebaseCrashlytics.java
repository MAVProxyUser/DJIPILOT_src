package com.google.firebase.crashlytics;

import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorHandle;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.Onboarding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

public class FirebaseCrashlytics {
    private static final int APP_EXCEPTION_CALLBACK_TIMEOUT_MS;
    private static final String FIREBASE_CRASHLYTICS_ANALYTICS_ORIGIN;
    private static final String LEGACY_CRASH_ANALYTICS_ORIGIN;
    private final CrashlyticsCore core;

    private FirebaseCrashlytics(CrashlyticsCore crashlyticsCore0) {
    }

    public Task checkForUnsentReports() {
    }

    public void deleteUnsentReports() {
    }

    public boolean didCrashOnPreviousExecution() {
    }

    public static FirebaseCrashlytics getInstance() {
    }

    static FirebaseCrashlytics init(FirebaseApp firebaseApp0, FirebaseInstanceIdInternal firebaseInstanceIdInternal0, CrashlyticsNativeComponent crashlyticsNativeComponent0, AnalyticsConnector analyticsConnector0) {

        class com.google.firebase.crashlytics.FirebaseCrashlytics.1 implements Callable {
            final CrashlyticsCore val$core;
            final boolean val$finishCoreInBackground;
            final Onboarding val$onboarding;
            final SettingsController val$settingsController;
            final ExecutorService val$threadPoolExecutor;

            com.google.firebase.crashlytics.FirebaseCrashlytics.1(Onboarding onboarding0, ExecutorService executorService0, SettingsController settingsController0, boolean z, CrashlyticsCore crashlyticsCore0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    public void log(String s) {
    }

    public void recordException(Throwable throwable0) {
    }

    public void sendUnsentReports() {
        this.core.sendUnsentReports();
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
    }

    public void setCustomKey(String s, double f) {
    }

    public void setCustomKey(String s, float f) {
    }

    public void setCustomKey(String s, int v) {
    }

    public void setCustomKey(String s, long v) {
    }

    public void setCustomKey(String s, String s1) {
    }

    public void setCustomKey(String s, boolean z) {
    }

    public void setUserId(String s) {
    }

    private static AnalyticsConnectorHandle subscribeToAnalyticsEvents(AnalyticsConnector analyticsConnector0, CrashlyticsAnalyticsListener crashlyticsAnalyticsListener0) {
        AnalyticsConnectorHandle analyticsConnector$AnalyticsConnectorHandle0 = analyticsConnector0.registerAnalyticsConnectorListener("clx", crashlyticsAnalyticsListener0);
        if(analyticsConnector$AnalyticsConnectorHandle0 == null) {
            Logger.getLogger().d("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            analyticsConnector$AnalyticsConnectorHandle0 = analyticsConnector0.registerAnalyticsConnectorListener("crash", crashlyticsAnalyticsListener0);
            if(analyticsConnector$AnalyticsConnectorHandle0 != null) {
                Logger.getLogger().w("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return analyticsConnector$AnalyticsConnectorHandle0;
    }
}

