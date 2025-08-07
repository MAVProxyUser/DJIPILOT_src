package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session extends Session {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder {
        private Application app;
        private Boolean crashed;
        private Device device;
        private Long endedAt;
        private ImmutableList events;
        private String generator;
        private Integer generatorType;
        private String identifier;
        private OperatingSystem os;
        private Long startedAt;
        private User user;

        Builder() {
        }

        private Builder(Session crashlyticsReport$Session0) {
        }

        Builder(Session crashlyticsReport$Session0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session.1 autoValue_CrashlyticsReport_Session$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public Session build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setApp(Application crashlyticsReport$Session$Application0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setCrashed(boolean z) {
            this.crashed = Boolean.valueOf(z);
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setDevice(Device crashlyticsReport$Session$Device0) {
            this.device = crashlyticsReport$Session$Device0;
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setEndedAt(Long long0) {
            this.endedAt = long0;
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setEvents(ImmutableList immutableList0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setGenerator(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setGeneratorType(int v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setIdentifier(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setOs(OperatingSystem crashlyticsReport$Session$OperatingSystem0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setStartedAt(long v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setUser(User crashlyticsReport$Session$User0) {
        }
    }

    private final Application app;
    private final boolean crashed;
    private final Device device;
    private final Long endedAt;
    private final ImmutableList events;
    private final String generator;
    private final int generatorType;
    private final String identifier;
    private final OperatingSystem os;
    private final long startedAt;
    private final User user;

    private AutoValue_CrashlyticsReport_Session(String s, String s1, long v, Long long0, boolean z, Application crashlyticsReport$Session$Application0, User crashlyticsReport$Session$User0, OperatingSystem crashlyticsReport$Session$OperatingSystem0, Device crashlyticsReport$Session$Device0, ImmutableList immutableList0, int v1) {
    }

    AutoValue_CrashlyticsReport_Session(String s, String s1, long v, Long long0, boolean z, Application crashlyticsReport$Session$Application0, User crashlyticsReport$Session$User0, OperatingSystem crashlyticsReport$Session$OperatingSystem0, Device crashlyticsReport$Session$Device0, ImmutableList immutableList0, int v1, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session.1 autoValue_CrashlyticsReport_Session$10) {
        this(s, s1, v, long0, z, crashlyticsReport$Session$Application0, crashlyticsReport$Session$User0, crashlyticsReport$Session$OperatingSystem0, crashlyticsReport$Session$Device0, immutableList0, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof Session)) {
            String s = ((Session)object0).getGenerator();
            if(this.generator.equals(s)) {
                String s1 = ((Session)object0).getIdentifier();
                if(!this.identifier.equals(s1)) {
                    return false;
                }
                long v = ((Session)object0).getStartedAt();
                if(this.startedAt != v) {
                    return false;
                }
                Long long0 = this.endedAt;
                if(long0 == null) {
                    if(((Session)object0).getEndedAt() != null) {
                        return false;
                    }
                }
                else if(!long0.equals(((Session)object0).getEndedAt())) {
                    return false;
                }
                boolean z = ((Session)object0).isCrashed();
                if(this.crashed != z) {
                    return false;
                }
                Application crashlyticsReport$Session$Application0 = ((Session)object0).getApp();
                if(!this.app.equals(crashlyticsReport$Session$Application0)) {
                    return false;
                }
                User crashlyticsReport$Session$User0 = this.user;
                if(crashlyticsReport$Session$User0 == null) {
                    if(((Session)object0).getUser() != null) {
                        return false;
                    }
                }
                else if(!crashlyticsReport$Session$User0.equals(((Session)object0).getUser())) {
                    return false;
                }
                OperatingSystem crashlyticsReport$Session$OperatingSystem0 = this.os;
                if(crashlyticsReport$Session$OperatingSystem0 == null) {
                    if(((Session)object0).getOs() != null) {
                        return false;
                    }
                }
                else if(!crashlyticsReport$Session$OperatingSystem0.equals(((Session)object0).getOs())) {
                    return false;
                }
                Device crashlyticsReport$Session$Device0 = this.device;
                if(crashlyticsReport$Session$Device0 == null) {
                    if(((Session)object0).getDevice() != null) {
                        return false;
                    }
                }
                else if(!crashlyticsReport$Session$Device0.equals(((Session)object0).getDevice())) {
                    return false;
                }
                ImmutableList immutableList0 = this.events;
                if(immutableList0 == null) {
                    if(((Session)object0).getEvents() != null) {
                        return false;
                    }
                    goto label_38;
                }
                if(immutableList0.equals(((Session)object0).getEvents())) {
                label_38:
                    int v1 = ((Session)object0).getGeneratorType();
                    return this.generatorType == v1;
                }
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public Application getApp() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public Device getDevice() {
        return this.device;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public Long getEndedAt() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public ImmutableList getEvents() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public String getGenerator() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public int getGeneratorType() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public String getIdentifier() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public OperatingSystem getOs() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public long getStartedAt() {
        return this.startedAt;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public User getUser() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public boolean isCrashed() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session
    public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session.1 {
    }

}

