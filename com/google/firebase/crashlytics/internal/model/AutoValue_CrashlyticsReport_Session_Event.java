package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Event extends Event {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder {
        private Application app;
        private Device device;
        private Log log;
        private Long timestamp;
        private String type;

        Builder() {
        }

        private Builder(Event crashlyticsReport$Session$Event0) {
        }

        Builder(Event crashlyticsReport$Session$Event0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event.1 autoValue_CrashlyticsReport_Session_Event$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Builder
        public Event build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setApp(Application crashlyticsReport$Session$Event$Application0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setDevice(Device crashlyticsReport$Session$Event$Device0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setLog(Log crashlyticsReport$Session$Event$Log0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setTimestamp(long v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setType(String s) {
        }
    }

    private final Application app;
    private final Device device;
    private final Log log;
    private final long timestamp;
    private final String type;

    private AutoValue_CrashlyticsReport_Session_Event(long v, String s, Application crashlyticsReport$Session$Event$Application0, Device crashlyticsReport$Session$Event$Device0, Log crashlyticsReport$Session$Event$Log0) {
        this.timestamp = v;
        this.type = s;
        this.app = crashlyticsReport$Session$Event$Application0;
        this.device = crashlyticsReport$Session$Event$Device0;
        this.log = crashlyticsReport$Session$Event$Log0;
    }

    AutoValue_CrashlyticsReport_Session_Event(long v, String s, Application crashlyticsReport$Session$Event$Application0, Device crashlyticsReport$Session$Event$Device0, Log crashlyticsReport$Session$Event$Log0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event.1 autoValue_CrashlyticsReport_Session_Event$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event
    public Application getApp() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event
    public Device getDevice() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event
    public Log getLog() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event
    public long getTimestamp() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event
    public String getType() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event
    public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event.1 {
    }

}

