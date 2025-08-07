package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Application extends Application {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder {
        private String displayVersion;
        private String identifier;
        private String installationUuid;
        private Organization organization;
        private String version;

        Builder() {
        }

        private Builder(Application crashlyticsReport$Session$Application0) {
        }

        Builder(Application crashlyticsReport$Session$Application0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application.1 autoValue_CrashlyticsReport_Session_Application$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Builder
        public Application build() {
            String s = this.identifier == null ? " identifier" : "";
            if(this.version == null) {
                s = s + " version";
            }
            if(s.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Application(this.identifier, this.version, this.displayVersion, this.organization, this.installationUuid, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setDisplayVersion(String s) {
            this.displayVersion = s;
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setIdentifier(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setInstallationUuid(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setOrganization(Organization crashlyticsReport$Session$Application$Organization0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setVersion(String s) {
        }
    }

    private final String displayVersion;
    private final String identifier;
    private final String installationUuid;
    private final Organization organization;
    private final String version;

    private AutoValue_CrashlyticsReport_Session_Application(String s, String s1, String s2, Organization crashlyticsReport$Session$Application$Organization0, String s3) {
    }

    AutoValue_CrashlyticsReport_Session_Application(String s, String s1, String s2, Organization crashlyticsReport$Session$Application$Organization0, String s3, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application.1 autoValue_CrashlyticsReport_Session_Application$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof Application)) {
            String s = ((Application)object0).getIdentifier();
            if(this.identifier.equals(s)) {
                String s1 = ((Application)object0).getVersion();
                if(!this.version.equals(s1)) {
                    return false;
                }
                String s2 = this.displayVersion;
                if(s2 == null) {
                    if(((Application)object0).getDisplayVersion() != null) {
                        return false;
                    }
                }
                else if(!s2.equals(((Application)object0).getDisplayVersion())) {
                    return false;
                }
                Organization crashlyticsReport$Session$Application$Organization0 = this.organization;
                if(crashlyticsReport$Session$Application$Organization0 == null) {
                    if(((Application)object0).getOrganization() != null) {
                        return false;
                    }
                }
                else if(!crashlyticsReport$Session$Application$Organization0.equals(((Application)object0).getOrganization())) {
                    return false;
                }
                String s3 = this.installationUuid;
                return s3 == null ? ((Application)object0).getInstallationUuid() == null : s3.equals(((Application)object0).getInstallationUuid());
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application
    public String getDisplayVersion() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application
    public String getIdentifier() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application
    public String getInstallationUuid() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application
    public Organization getOrganization() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application
    public String getVersion() {
    }

    @Override
    public int hashCode() {
        int v = ((this.identifier.hashCode() ^ 1000003) * 1000003 ^ this.version.hashCode()) * 1000003;
        int v1 = 0;
        int v2 = this.displayVersion == null ? 0 : this.displayVersion.hashCode();
        int v3 = this.organization == null ? 0 : this.organization.hashCode();
        String s = this.installationUuid;
        if(s != null) {
            v1 = s.hashCode();
        }
        return ((v ^ v2) * 1000003 ^ v3) * 1000003 ^ v1;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application
    protected com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application.1 {
    }

}

