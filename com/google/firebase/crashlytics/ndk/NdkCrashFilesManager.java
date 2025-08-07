package com.google.firebase.crashlytics.ndk;

import java.io.File;

class NdkCrashFilesManager implements CrashFilesManager {
    private final File rootPath;

    NdkCrashFilesManager(File file0) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.CrashFilesManager
    public void deleteSessionFilesDirectory(String s) {
    }

    @Override  // com.google.firebase.crashlytics.ndk.CrashFilesManager
    public File getSessionFileDirectory(String s) {
        return NdkCrashFilesManager.prepareDirectory(new File(this.rootPath, s));
    }

    @Override  // com.google.firebase.crashlytics.ndk.CrashFilesManager
    public boolean hasSessionFileDirectory(String s) {
    }

    private static File prepareDirectory(File file0) {
    }

    private static void recursiveDelete(File file0) {
    }
}

