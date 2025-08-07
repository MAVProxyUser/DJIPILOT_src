package com.google.firebase.crashlytics.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import com.google.firebase.crashlytics.internal.settings.model.AppRequestData;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.network.UpdateAppSpiCall;
import java.util.concurrent.Executor;

public class Onboarding {
    static final String CRASHLYTICS_API_ENDPOINT;
    private final FirebaseApp app;
    private String applicationLabel;
    private final Context context;
    private DataCollectionArbiter dataCollectionArbiter;
    private IdManager idManager;
    private String installerPackageName;
    private PackageInfo packageInfo;
    private PackageManager packageManager;
    private String packageName;
    private final HttpRequestFactory requestFactory;
    private String targetAndroidSdkVersion;
    private String versionCode;
    private String versionName;

    public Onboarding(FirebaseApp firebaseApp0, Context context0, IdManager idManager0, DataCollectionArbiter dataCollectionArbiter0) {
    }

    static void access$000(Onboarding onboarding0, AppSettingsData appSettingsData0, String s, SettingsController settingsController0, Executor executor0, boolean z) {
        onboarding0.performAutoConfigure(appSettingsData0, s, settingsController0, executor0, z);
    }

    private AppRequestData buildAppRequest(String s, String s1) {
    }

    public void doOnboarding(Executor executor0, SettingsController settingsController0) {

        class com.google.firebase.crashlytics.internal.Onboarding.1 implements SuccessContinuation {
            final Executor val$backgroundExecutor;
            final String val$googleAppId;
            final SettingsController val$settingsDataController;

            com.google.firebase.crashlytics.internal.Onboarding.1(Onboarding onboarding0, String s, SettingsController settingsController0, Executor executor0) {
            }

            public Task then(AppSettingsData appSettingsData0) throws Exception {
            }

            @Override  // com.google.android.gms.tasks.SuccessContinuation
            public Task then(Object object0) throws Exception {
            }
        }


        class com.google.firebase.crashlytics.internal.Onboarding.2 implements SuccessContinuation {
            final SettingsController val$settingsDataController;

            com.google.firebase.crashlytics.internal.Onboarding.2(Onboarding onboarding0, SettingsController settingsController0) {
            }

            @Override  // com.google.android.gms.tasks.SuccessContinuation
            public Task then(Object object0) throws Exception {
                return this.then(((Void)object0));
            }

            public Task then(Void void0) throws Exception {
            }
        }

    }

    public Context getContext() {
    }

    private IdManager getIdManager() {
    }

    String getOverridenSpiEndpoint() {
    }

    private static String getVersion() {
    }

    public boolean onPreExecute() {
    }

    private void performAutoConfigure(AppSettingsData appSettingsData0, String s, SettingsController settingsController0, Executor executor0, boolean z) {
    }

    private boolean performCreateApp(AppSettingsData appSettingsData0, String s, boolean z) {
    }

    private boolean performUpdateApp(AppSettingsData appSettingsData0, String s, boolean z) {
        AppRequestData appRequestData0 = this.buildAppRequest(appSettingsData0.organizationId, s);
        return new UpdateAppSpiCall(this.getOverridenSpiEndpoint(), appSettingsData0.url, this.requestFactory, Onboarding.getVersion()).invoke(appRequestData0, z);
    }

    public SettingsController retrieveSettingsData(Context context0, FirebaseApp firebaseApp0, Executor executor0) {

        class com.google.firebase.crashlytics.internal.Onboarding.3 implements Continuation {
            com.google.firebase.crashlytics.internal.Onboarding.3() {
                Onboarding.this = onboarding0;
                super();
            }

            @Override  // com.google.android.gms.tasks.Continuation
            public Object then(Task task0) throws Exception {
                if(!task0.isSuccessful()) {
                    Logger.getLogger().e("Error fetching settings.", task0.getException());
                }
                return null;
            }
        }

    }
}

