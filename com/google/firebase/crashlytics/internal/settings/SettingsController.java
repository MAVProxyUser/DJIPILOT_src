package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SettingsRequest;
import com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

public class SettingsController implements SettingsDataProvider {
    private static final String PREFS_BUILD_INSTANCE_IDENTIFIER;
    private static final String SETTINGS_URL_FORMAT;
    private final AtomicReference appSettingsData;
    private final CachedSettingsIo cachedSettingsIo;
    private final Context context;
    private final CurrentTimeProvider currentTimeProvider;
    private final DataCollectionArbiter dataCollectionArbiter;
    private final AtomicReference settings;
    private final SettingsJsonParser settingsJsonParser;
    private final SettingsRequest settingsRequest;
    private final SettingsSpiCall settingsSpiCall;

    SettingsController(Context context0, SettingsRequest settingsRequest0, CurrentTimeProvider currentTimeProvider0, SettingsJsonParser settingsJsonParser0, CachedSettingsIo cachedSettingsIo0, SettingsSpiCall settingsSpiCall0, DataCollectionArbiter dataCollectionArbiter0) {
        this.settings = new AtomicReference();
        this.appSettingsData = new AtomicReference(new TaskCompletionSource());
        this.context = context0;
        this.settingsRequest = settingsRequest0;
        this.currentTimeProvider = currentTimeProvider0;
        this.settingsJsonParser = settingsJsonParser0;
        this.cachedSettingsIo = cachedSettingsIo0;
        this.settingsSpiCall = settingsSpiCall0;
        this.dataCollectionArbiter = dataCollectionArbiter0;
        Settings settings0 = DefaultSettingsJsonTransform.defaultSettings(currentTimeProvider0);
        this.settings.set(settings0);
    }

    static SettingsSpiCall access$100(SettingsController settingsController0) {
    }

    static SettingsJsonParser access$200(SettingsController settingsController0) {
    }

    static CachedSettingsIo access$300(SettingsController settingsController0) {
        return settingsController0.cachedSettingsIo;
    }

    static void access$400(SettingsController settingsController0, JSONObject jSONObject0, String s) throws JSONException {
    }

    static boolean access$500(SettingsController settingsController0, String s) {
    }

    static AtomicReference access$600(SettingsController settingsController0) {
    }

    static AtomicReference access$700(SettingsController settingsController0) {
    }

    boolean buildInstanceIdentifierChanged() {
    }

    public static SettingsController create(Context context0, String s, IdManager idManager0, HttpRequestFactory httpRequestFactory0, String s1, String s2, String s3, DataCollectionArbiter dataCollectionArbiter0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.SettingsDataProvider
    public Task getAppSettings() {
        return ((TaskCompletionSource)this.appSettingsData.get()).getTask();
    }

    private SettingsData getCachedSettingsData(SettingsCacheBehavior settingsCacheBehavior0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.SettingsDataProvider
    public Settings getSettings() {
    }

    private String getStoredBuildInstanceIdentifier() {
    }

    public Task loadSettingsData(SettingsCacheBehavior settingsCacheBehavior0, Executor executor0) {

        class com.google.firebase.crashlytics.internal.settings.SettingsController.1 implements SuccessContinuation {
            com.google.firebase.crashlytics.internal.settings.SettingsController.1(SettingsController settingsController0) {
            }

            @Override  // com.google.android.gms.tasks.SuccessContinuation
            public Task then(Object object0) throws Exception {
                return this.then(((Void)object0));
            }

            public Task then(Void void0) throws Exception {
                SettingsRequest settingsRequest0 = SettingsController.this.settingsRequest;
                JSONObject jSONObject0 = SettingsController.access$100(SettingsController.this).invoke(settingsRequest0, true);
                if(jSONObject0 != null) {
                    SettingsData settingsData0 = SettingsController.access$200(SettingsController.this).parseSettingsJson(jSONObject0);
                    long v = settingsData0.getExpiresAtMillis();
                    SettingsController.access$300(SettingsController.this).writeCachedSettings(v, jSONObject0);
                    SettingsController.access$400(SettingsController.this, jSONObject0, "Loaded settings: ");
                    String s = SettingsController.this.settingsRequest.instanceId;
                    SettingsController.access$500(SettingsController.this, s);
                    SettingsController.access$600(SettingsController.this).set(settingsData0);
                    ((TaskCompletionSource)SettingsController.access$700(SettingsController.this).get()).trySetResult(settingsData0.getAppSettingsData());
                    TaskCompletionSource taskCompletionSource0 = new TaskCompletionSource();
                    taskCompletionSource0.trySetResult(settingsData0.getAppSettingsData());
                    SettingsController.access$700(SettingsController.this).set(taskCompletionSource0);
                }
                return Tasks.forResult(null);
            }
        }

    }

    public Task loadSettingsData(Executor executor0) {
    }

    private void logSettings(JSONObject jSONObject0, String s) throws JSONException {
    }

    private boolean setStoredBuildInstanceIdentifier(String s) {
    }
}

