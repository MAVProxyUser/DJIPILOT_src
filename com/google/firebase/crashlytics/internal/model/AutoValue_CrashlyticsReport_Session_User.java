package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_User extends User {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder {
        private String identifier;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$User$Builder
        public User build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$User$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder setIdentifier(String s) {
            if(s != null) {
                this.identifier = s;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }
    }

    private final String identifier;

    private AutoValue_CrashlyticsReport_Session_User(String s) {
    }

    AutoValue_CrashlyticsReport_Session_User(String s, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_User.1 autoValue_CrashlyticsReport_Session_User$10) {
        this(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof User)) {
            String s = ((User)object0).getIdentifier();
            return this.identifier.equals(s);
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$User
    public String getIdentifier() {
    }

    @Override
    public int hashCode() {
        return this.identifier.hashCode() ^ 1000003;
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_User.1 {
    }

}

