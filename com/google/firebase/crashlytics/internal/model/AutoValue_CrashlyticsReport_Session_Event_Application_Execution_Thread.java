package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread extends Thread {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder {
        private ImmutableList frames;
        private Integer importance;
        private String name;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Thread$Builder
        public Thread build() {
            String s = this.name == null ? " name" : "";
            if(this.importance == null) {
                s = s + " importance";
            }
            if(this.frames == null) {
                s = s + " frames";
            }
            if(s.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(this.name, ((int)this.importance), this.frames, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Thread$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder setFrames(ImmutableList immutableList0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Thread$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder setImportance(int v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Thread$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder setName(String s) {
        }
    }

    private final ImmutableList frames;
    private final int importance;
    private final String name;

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(String s, int v, ImmutableList immutableList0) {
    }

    AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(String s, int v, ImmutableList immutableList0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.1 autoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Thread
    public ImmutableList getFrames() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Thread
    public int getImportance() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Thread
    public String getName() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.1 {
    }

}

