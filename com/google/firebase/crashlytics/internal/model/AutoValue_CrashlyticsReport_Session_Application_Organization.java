package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Application_Organization extends Organization {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder {
        private String clsId;

        Builder() {
        }

        private Builder(Organization crashlyticsReport$Session$Application$Organization0) {
        }

        Builder(Organization crashlyticsReport$Session$Application$Organization0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application_Organization.1 autoValue_CrashlyticsReport_Session_Application_Organization$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Organization$Builder
        public Organization build() {
            String s = this.clsId == null ? " clsId" : "";
            if(s.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Application_Organization(this.clsId, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Organization$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder setClsId(String s) {
        }
    }

    private final String clsId;

    private AutoValue_CrashlyticsReport_Session_Application_Organization(String s) {
    }

    AutoValue_CrashlyticsReport_Session_Application_Organization(String s, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application_Organization.1 autoValue_CrashlyticsReport_Session_Application_Organization$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Organization
    public String getClsId() {
        return this.clsId;
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Application$Organization
    protected com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application_Organization.1 {
    }

}

