package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;

class FirebaseCrashlyticsNdk implements CrashlyticsNativeComponent {
    private static final String FILES_PATH;
    private final NativeComponentController controller;

    FirebaseCrashlyticsNdk(NativeComponentController nativeComponentController0) {
    }

    static FirebaseCrashlyticsNdk create(Context context0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public boolean finalizeSession(String s) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public NativeSessionFileProvider getSessionFileProvider(String s) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public boolean hasCrashDataForSession(String s) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public boolean openSession(String s) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void writeBeginSession(String s, String s1, long v) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void writeSessionApp(String s, String s1, String s2, String s3, String s4, int v, String s5) {
        this.controller.writeSessionApp(s, s1, s2, s3, s4, v, s5);
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void writeSessionDevice(String s, int v, String s1, int v1, long v2, long v3, boolean z, int v4, String s2, String s3) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void writeSessionOs(String s, String s1, String s2, boolean z) {
    }
}

