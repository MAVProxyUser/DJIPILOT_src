package com.google.firebase.crashlytics.ndk;

import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import java.io.File;

class SessionFilesProvider implements NativeSessionFileProvider {
    private final SessionFiles sessionFiles;

    SessionFilesProvider(SessionFiles sessionFiles0) {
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
    }

    @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public File getMinidumpFile() {
    }

    @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public File getOsFile() {
        return this.sessionFiles.os;
    }

    @Override  // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public File getSessionFile() {
        return this.sessionFiles.session;
    }
}

