package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Event_Log extends Log {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder {
        private String content;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Log$Builder
        public Log build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Log$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder setContent(String s) {
            if(s != null) {
                this.content = s;
                return this;
            }
            throw new NullPointerException("Null content");
        }
    }

    private final String content;

    private AutoValue_CrashlyticsReport_Session_Event_Log(String s) {
    }

    AutoValue_CrashlyticsReport_Session_Event_Log(String s, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Log.1 autoValue_CrashlyticsReport_Session_Event_Log$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Log
    public String getContent() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Log.1 {
    }

}

