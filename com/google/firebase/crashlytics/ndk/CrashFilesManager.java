package com.google.firebase.crashlytics.ndk;

import java.io.File;

interface CrashFilesManager {
    void deleteSessionFilesDirectory(String arg1);

    File getSessionFileDirectory(String arg1);

    boolean hasSessionFileDirectory(String arg1);
}

