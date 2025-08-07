package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.FeaturesSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SessionSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONException;
import org.json.JSONObject;

class SettingsV3JsonTransform implements SettingsJsonTransform {
    private static final String CRASHLYTICS_APP_URL;
    private static final String CRASHLYTICS_APP_URL_FORMAT;
    private static final String NDK_REPORTS_URL_FORMAT;
    private static final String REPORTS_URL_FORMAT;

    private static AppSettingsData buildAppDataFrom(JSONObject jSONObject0, JSONObject jSONObject1) throws JSONException {
    }

    private static FeaturesSettingsData buildFeaturesSessionDataFrom(JSONObject jSONObject0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public SettingsData buildFromJson(CurrentTimeProvider currentTimeProvider0, JSONObject jSONObject0) throws JSONException {
    }

    private static SessionSettingsData defaultSessionData() {
        return new SessionSettingsData(8, 4);
    }

    private static long getExpiresAtFrom(CurrentTimeProvider currentTimeProvider0, long v, JSONObject jSONObject0) {
    }

    private JSONObject toAppJson(AppSettingsData appSettingsData0) throws JSONException {
    }

    private JSONObject toFabricJson(AppSettingsData appSettingsData0) throws JSONException {
    }

    private JSONObject toFeaturesJson(FeaturesSettingsData featuresSettingsData0) throws JSONException {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public JSONObject toJson(SettingsData settingsData0) throws JSONException {
    }
}

