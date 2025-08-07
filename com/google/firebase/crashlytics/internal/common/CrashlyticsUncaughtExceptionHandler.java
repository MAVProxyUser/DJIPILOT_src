package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.util.concurrent.atomic.AtomicBoolean;

class CrashlyticsUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
    interface CrashListener {
        void onUncaughtException(SettingsDataProvider arg1, Thread arg2, Throwable arg3);
    }

    private final CrashListener crashListener;
    private final Thread.UncaughtExceptionHandler defaultHandler;
    private final AtomicBoolean isHandlingException;
    private final SettingsDataProvider settingsDataProvider;

    public CrashlyticsUncaughtExceptionHandler(CrashListener crashlyticsUncaughtExceptionHandler$CrashListener0, SettingsDataProvider settingsDataProvider0, Thread.UncaughtExceptionHandler thread$UncaughtExceptionHandler0) {
        this.crashListener = crashlyticsUncaughtExceptionHandler$CrashListener0;
        this.settingsDataProvider = settingsDataProvider0;
        this.defaultHandler = thread$UncaughtExceptionHandler0;
        this.isHandlingException = new AtomicBoolean(false);
    }

    boolean isHandlingException() {
    }

    @Override
    public void uncaughtException(Thread thread0, Throwable throwable0) {
    }
}

