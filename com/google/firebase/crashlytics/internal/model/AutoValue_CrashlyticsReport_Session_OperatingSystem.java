package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_OperatingSystem extends OperatingSystem {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder {
        private String buildVersion;
        private Boolean jailbroken;
        private Integer platform;
        private String version;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem$Builder
        public OperatingSystem build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setBuildVersion(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setJailbroken(boolean z) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setPlatform(int v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setVersion(String s) {
        }
    }

    private final String buildVersion;
    private final boolean jailbroken;
    private final int platform;
    private final String version;

    private AutoValue_CrashlyticsReport_Session_OperatingSystem(int v, String s, String s1, boolean z) {
    }

    AutoValue_CrashlyticsReport_Session_OperatingSystem(int v, String s, String s1, boolean z, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_OperatingSystem.1 autoValue_CrashlyticsReport_Session_OperatingSystem$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem
    public String getBuildVersion() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem
    public int getPlatform() {
        return this.platform;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem
    public String getVersion() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$OperatingSystem
    public boolean isJailbroken() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_OperatingSystem.1 {
    }

}

