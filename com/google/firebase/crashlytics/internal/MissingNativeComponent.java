package com.google.firebase.crashlytics.internal;

import java.io.File;

public final class MissingNativeComponent implements CrashlyticsNativeComponent {
    static final class MissingNativeSessionFileProvider implements NativeSessionFileProvider {
        private MissingNativeSessionFileProvider() {
        }

        MissingNativeSessionFileProvider(com.google.firebase.crashlytics.internal.MissingNativeComponent.1 missingNativeComponent$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File getAppFile() {
        }

        @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File getBinaryImagesFile() {
        }

        @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File getDeviceFile() {
        }

        @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File getMetadataFile() {
            return null;
        }

        @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File getMinidumpFile() {
        }

        @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File getOsFile() {
        }

        @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File getSessionFile() {
        }
    }

    private static final NativeSessionFileProvider MISSING_NATIVE_SESSION_FILE_PROVIDER;

    static {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public boolean finalizeSession(String s) {
        return true;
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
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void writeSessionDevice(String s, int v, String s1, int v1, long v2, long v3, boolean z, int v4, String s2, String s3) {
    }

    @Override  // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void writeSessionOs(String s, String s1, String s2, boolean z) {
    }

    class com.google.firebase.crashlytics.internal.MissingNativeComponent.1 {
    }

}

