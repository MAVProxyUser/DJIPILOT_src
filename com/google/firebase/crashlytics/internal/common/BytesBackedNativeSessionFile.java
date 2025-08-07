package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

class BytesBackedNativeSessionFile implements NativeSessionFile {
    private final byte[] bytes;
    private final String dataTransportFilename;
    private final String reportsEndpointFilename;

    BytesBackedNativeSessionFile(String s, String s1, byte[] arr_b) {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public File asFilePayload() {
    }

    private byte[] asGzippedBytes() {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public String getReportsEndpointFilename() {
        return this.reportsEndpointFilename;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public InputStream getStream() {
        return this.isEmpty() ? null : new ByteArrayInputStream(this.bytes);
    }

    private boolean isEmpty() {
        return this.bytes == null || this.bytes.length == 0;
    }
}

