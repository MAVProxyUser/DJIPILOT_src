package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CrashlyticsCore {
    private static final float CLS_DEFAULT_PROCESS_DELAY;
    static final String CRASHLYTICS_REQUIRE_BUILD_ID;
    static final boolean CRASHLYTICS_REQUIRE_BUILD_ID_DEFAULT;
    static final String CRASH_MARKER_FILE_NAME;
    static final int DEFAULT_MAIN_HANDLER_TIMEOUT_SEC;
    private static final String INITIALIZATION_MARKER_FILE_NAME;
    private static final String MISSING_BUILD_ID_MSG;
    private final AnalyticsEventLogger analyticsEventLogger;
    private final FirebaseApp app;
    private CrashlyticsBackgroundWorker backgroundWorker;
    private final BreadcrumbSource breadcrumbSource;
    private final Context context;
    private CrashlyticsController controller;
    private ExecutorService crashHandlerExecutor;
    private CrashlyticsFileMarker crashMarker;
    private final DataCollectionArbiter dataCollectionArbiter;
    private boolean didCrashOnPreviousExecution;
    private final IdManager idManager;
    private CrashlyticsFileMarker initializationMarker;
    private CrashlyticsNativeComponent nativeComponent;
    private final long startTime;

    public CrashlyticsCore(FirebaseApp firebaseApp0, IdManager idManager0, CrashlyticsNativeComponent crashlyticsNativeComponent0, DataCollectionArbiter dataCollectionArbiter0, BreadcrumbSource breadcrumbSource0, AnalyticsEventLogger analyticsEventLogger0, ExecutorService executorService0) {
    }

    static Task access$000(CrashlyticsCore crashlyticsCore0, SettingsDataProvider settingsDataProvider0) {
    }

    static CrashlyticsFileMarker access$100(CrashlyticsCore crashlyticsCore0) {
        return crashlyticsCore0.initializationMarker;
    }

    static CrashlyticsController access$200(CrashlyticsCore crashlyticsCore0) {
    }

    private void checkForPreviousCrash() {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsCore.4 implements Callable {
            com.google.firebase.crashlytics.internal.common.CrashlyticsCore.4(CrashlyticsCore crashlyticsCore0) {
            }

            public Boolean call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
                return this.call();
            }
        }

    }

    public Task checkForUnsentReports() {
        return this.controller.checkForUnsentReports();
    }

    public Task deleteUnsentReports() {
    }

    public boolean didCrashOnPreviousExecution() {
    }

    boolean didPreviousInitializationFail() {
        return this.initializationMarker.isPresent();
    }

    private Task doBackgroundInitialization(SettingsDataProvider settingsDataProvider0) {
    }

    public Task doBackgroundInitializationAsync(SettingsDataProvider settingsDataProvider0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsCore.1 implements Callable {
            final SettingsDataProvider val$settingsProvider;

            com.google.firebase.crashlytics.internal.common.CrashlyticsCore.1(CrashlyticsCore crashlyticsCore0, SettingsDataProvider settingsDataProvider0) {
            }

            public Task call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    private void finishInitSynchronously(SettingsDataProvider settingsDataProvider0) {
        com.google.firebase.crashlytics.internal.common.CrashlyticsCore.2 crashlyticsCore$20 = new Runnable(settingsDataProvider0) {
            final SettingsDataProvider val$settingsDataProvider;

            {
                CrashlyticsCore.this = crashlyticsCore0;
                this.val$settingsDataProvider = settingsDataProvider0;
                super();
            }

            @Override
            public void run() {
            }
        };
        Future future0 = this.crashHandlerExecutor.submit(crashlyticsCore$20);
        Logger.getLogger().d("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            future0.get(4L, TimeUnit.SECONDS);
        }
        catch(InterruptedException interruptedException0) {
            Logger.getLogger().e("Crashlytics was interrupted during initialization.", interruptedException0);
        }
        catch(ExecutionException executionException0) {
            Logger.getLogger().e("Problem encountered during Crashlytics initialization.", executionException0);
        }
        catch(TimeoutException timeoutException0) {
            Logger.getLogger().e("Crashlytics timed out during initialization.", timeoutException0);
        }
    }

    CrashlyticsController getController() {
    }

    public static String getVersion() {
    }

    static boolean isBuildIdValid(String s, boolean z) {
    }

    public void log(String s) {
    }

    public void logException(Throwable throwable0) {
    }

    void markInitializationComplete() {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsCore.3 implements Callable {
            com.google.firebase.crashlytics.internal.common.CrashlyticsCore.3(CrashlyticsCore crashlyticsCore0) {
            }

            public Boolean call() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    void markInitializationStarted() {
    }

    public boolean onPreExecute(SettingsDataProvider settingsDataProvider0) {
    }

    public Task sendUnsentReports() {
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
    }

    public void setCustomKey(String s, String s1) {
    }

    public void setUserId(String s) {
    }
}

