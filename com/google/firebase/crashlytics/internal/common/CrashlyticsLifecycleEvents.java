package com.google.firebase.crashlytics.internal.common;

interface CrashlyticsLifecycleEvents {
    void onBeginSession(String arg1, long arg2);

    void onCustomKey(String arg1, String arg2);

    void onEndSession();

    void onLog(long arg1, String arg2);

    void onUserId(String arg1);
}

