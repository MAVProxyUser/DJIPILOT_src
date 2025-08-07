package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONException;
import org.json.JSONObject;

public class SettingsJsonParser {
    private final CurrentTimeProvider currentTimeProvider;

    SettingsJsonParser(CurrentTimeProvider currentTimeProvider0) {
        this.currentTimeProvider = currentTimeProvider0;
    }

    private static SettingsJsonTransform getJsonTransformForVersion(int v) {
    }

    public SettingsData parseSettingsJson(JSONObject jSONObject0) throws JSONException {
    }
}

