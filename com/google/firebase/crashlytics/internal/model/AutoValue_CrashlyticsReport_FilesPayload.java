package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_FilesPayload extends FilesPayload {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder {
        private ImmutableList files;
        private String orgId;

        Builder() {
        }

        private Builder(FilesPayload crashlyticsReport$FilesPayload0) {
            this.files = crashlyticsReport$FilesPayload0.getFiles();
            this.orgId = crashlyticsReport$FilesPayload0.getOrgId();
        }

        Builder(FilesPayload crashlyticsReport$FilesPayload0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload.1 autoValue_CrashlyticsReport_FilesPayload$10) {
            this(crashlyticsReport$FilesPayload0);
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$Builder
        public FilesPayload build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder setFiles(ImmutableList immutableList0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder setOrgId(String s) {
        }
    }

    private final ImmutableList files;
    private final String orgId;

    private AutoValue_CrashlyticsReport_FilesPayload(ImmutableList immutableList0, String s) {
    }

    AutoValue_CrashlyticsReport_FilesPayload(ImmutableList immutableList0, String s, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload.1 autoValue_CrashlyticsReport_FilesPayload$10) {
        this(immutableList0, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof FilesPayload)) {
            ImmutableList immutableList0 = ((FilesPayload)object0).getFiles();
            if(this.files.equals(immutableList0)) {
                String s = this.orgId;
                return s == null ? ((FilesPayload)object0).getOrgId() == null : s.equals(((FilesPayload)object0).getOrgId());
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload
    public ImmutableList getFiles() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload
    public String getOrgId() {
    }

    @Override
    public int hashCode() {
        int v = (this.files.hashCode() ^ 1000003) * 1000003;
        return this.orgId == null ? v : v ^ this.orgId.hashCode();
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload
    com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload.1 {
    }

}

