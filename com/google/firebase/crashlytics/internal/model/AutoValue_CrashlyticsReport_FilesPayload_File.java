package com.google.firebase.crashlytics.internal.model;

import java.util.Arrays;

final class AutoValue_CrashlyticsReport_FilesPayload_File extends File {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder {
        private byte[] contents;
        private String filename;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File$Builder
        public File build() {
            String s = this.filename == null ? " filename" : "";
            if(this.contents == null) {
                s = s + " contents";
            }
            if(s.isEmpty()) {
                return new AutoValue_CrashlyticsReport_FilesPayload_File(this.filename, this.contents, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder setContents(byte[] arr_b) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder setFilename(String s) {
        }
    }

    private final byte[] contents;
    private final String filename;

    private AutoValue_CrashlyticsReport_FilesPayload_File(String s, byte[] arr_b) {
    }

    AutoValue_CrashlyticsReport_FilesPayload_File(String s, byte[] arr_b, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload_File.1 autoValue_CrashlyticsReport_FilesPayload_File$10) {
        this(s, arr_b);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File
    public byte[] getContents() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File
    public String getFilename() {
        return this.filename;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "File{filename=" + this.filename + ", contents=" + Arrays.toString(this.contents) + "}";
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload_File.1 {
    }

}

