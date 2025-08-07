package com.google.firebase.crashlytics.internal;

public interface CrashlyticsNativeComponent {
    boolean finalizeSession(String arg1);

    NativeSessionFileProvider getSessionFileProvider(String arg1);

    boolean hasCrashDataForSession(String arg1);

    boolean openSession(String arg1);

    void writeBeginSession(String arg1, String arg2, long arg3);

    void writeSessionApp(String arg1, String arg2, String arg3, String arg4, String arg5, int arg6, String arg7);

    void writeSessionDevice(String arg1, int arg2, String arg3, int arg4, long arg5, long arg6, boolean arg7, int arg8, String arg9, String arg10);

    void writeSessionOs(String arg1, String arg2, String arg3, boolean arg4);
}

