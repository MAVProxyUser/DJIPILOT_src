package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONException;
import org.json.JSONObject;

interface SettingsJsonTransform {
    SettingsData buildFromJson(CurrentTimeProvider arg1, JSONObject arg2) throws JSONException;

    JSONObject toJson(SettingsData arg1) throws JSONException;
}

