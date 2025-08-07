package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import java.io.File;
import java.nio.charset.Charset;

class BreakpadController implements NativeComponentController {
    private static final String APP_METADATA_FILE;
    private static final String DEVICE_METADATA_FILE;
    private static final String OS_METADATA_FILE;
    private static final String SESSION_METADATA_FILE;
    private static final Charset UTF_8;
    private final Context context;
    private final CrashFilesManager filesManager;
    private final NativeApi nativeApi;

    static {
    }

    BreakpadController(Context context0, NativeApi nativeApi0, CrashFilesManager crashFilesManager0) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public boolean finalizeSession(String s) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public SessionFiles getFilesForSession(String s) {
    }

    private static File getSingleFileWithExtension(File file0, String s) {
        File[] arr_file = file0.listFiles();
        for(int v = 0; v < arr_file.length; ++v) {
            File file1 = arr_file[v];
            if(file1.getName().endsWith(s)) {
                return file1;
            }
        }
        return null;
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public boolean hasCrashDataForSession(String s) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public boolean initialize(String s) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeBeginSession(String s, String s1, long v) {
        this.writeSessionJsonFile(s, SessionMetadataJsonSerializer.serializeBeginSession(s, s1, v), "session.json");
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeSessionApp(String s, String s1, String s2, String s3, String s4, int v, String s5) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeSessionDevice(String s, int v, String s1, int v1, long v2, long v3, boolean z, int v4, String s2, String s3) {
    }

    private void writeSessionJsonFile(String s, String s1, String s2) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeSessionOs(String s, String s1, String s2, boolean z) {
    }

    private static void writeTextFile(File file0, String s) {
    }
}

