package com.google.firebase.crashlytics.internal.settings.model;

public class SettingsData implements Settings {
    public final AppSettingsData appData;
    public final int cacheDuration;
    public final long expiresAtMillis;
    public final FeaturesSettingsData featuresData;
    public final SessionSettingsData sessionData;
    public final int settingsVersion;

    public SettingsData(long v, AppSettingsData appSettingsData0, SessionSettingsData sessionSettingsData0, FeaturesSettingsData featuresSettingsData0, int v1, int v2) {
    }

    public AppSettingsData getAppSettingsData() {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.model.Settings
    public int getCacheDuration() {
        return this.cacheDuration;
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.model.Settings
    public long getExpiresAtMillis() {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.model.Settings
    public FeaturesSettingsData getFeaturesData() {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.model.Settings
    public SessionSettingsData getSessionData() {
        return this.sessionData;
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.model.Settings
    public int getSettingsVersion() {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.model.Settings
    public boolean isExpired(long v) {
    }
}

