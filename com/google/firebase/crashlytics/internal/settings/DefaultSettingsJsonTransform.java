package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.FeaturesSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SessionSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONException;
import org.json.JSONObject;

class DefaultSettingsJsonTransform implements SettingsJsonTransform {
    private static AppSettingsData buildAppDataFrom(JSONObject jSONObject0) throws JSONException {
    }

    private static FeaturesSettingsData buildFeaturesSessionDataFrom(JSONObject jSONObject0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public SettingsData buildFromJson(CurrentTimeProvider currentTimeProvider0, JSONObject jSONObject0) throws JSONException {
        int v = jSONObject0.optInt("settings_version", 0);
        int v1 = jSONObject0.optInt("cache_duration", 3600);
        AppSettingsData appSettingsData0 = DefaultSettingsJsonTransform.buildAppDataFrom(jSONObject0.getJSONObject("app"));
        SessionSettingsData sessionSettingsData0 = DefaultSettingsJsonTransform.buildSessionDataFrom(jSONObject0.getJSONObject("session"));
        FeaturesSettingsData featuresSettingsData0 = DefaultSettingsJsonTransform.buildFeaturesSessionDataFrom(jSONObject0.getJSONObject("features"));
        return new SettingsData(DefaultSettingsJsonTransform.getExpiresAtFrom(currentTimeProvider0, ((long)v1), jSONObject0), appSettingsData0, sessionSettingsData0, featuresSettingsData0, v, v1);
    }

    private static SessionSettingsData buildSessionDataFrom(JSONObject jSONObject0) {
    }

    static Settings defaultSettings(CurrentTimeProvider currentTimeProvider0) {
    }

    private static long getExpiresAtFrom(CurrentTimeProvider currentTimeProvider0, long v, JSONObject jSONObject0) {
    }

    private JSONObject toAppJson(AppSettingsData appSettingsData0) throws JSONException {
    }

    private JSONObject toFeaturesJson(FeaturesSettingsData featuresSettingsData0) throws JSONException {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public JSONObject toJson(SettingsData settingsData0) throws JSONException {
    }

    private JSONObject toSessionJson(SessionSettingsData sessionSettingsData0) throws JSONException {
        return new JSONObject().put("max_custom_exception_events", sessionSettingsData0.maxCustomExceptionEvents).put("max_complete_sessions_count", sessionSettingsData0.maxCompleteSessionsCount);
    }
}

