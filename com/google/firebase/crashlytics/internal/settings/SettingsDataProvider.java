package com.google.firebase.crashlytics.internal.settings;

import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.settings.model.Settings;

public interface SettingsDataProvider {
    Task getAppSettings();

    Settings getSettings();
}

