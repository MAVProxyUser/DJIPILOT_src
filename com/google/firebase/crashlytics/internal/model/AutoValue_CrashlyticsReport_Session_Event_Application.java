package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Event_Application extends Application {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder {
        private Boolean background;
        private ImmutableList customAttributes;
        private Execution execution;
        private Integer uiOrientation;

        Builder() {
        }

        private Builder(Application crashlyticsReport$Session$Event$Application0) {
            this.execution = crashlyticsReport$Session$Event$Application0.getExecution();
            this.customAttributes = crashlyticsReport$Session$Event$Application0.getCustomAttributes();
            this.background = crashlyticsReport$Session$Event$Application0.getBackground();
            this.uiOrientation = crashlyticsReport$Session$Event$Application0.getUiOrientation();
        }

        Builder(Application crashlyticsReport$Session$Event$Application0, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application.1 autoValue_CrashlyticsReport_Session_Event_Application$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Builder
        public Application build() {
            String s = this.execution == null ? " execution" : "";
            if(this.uiOrientation == null) {
                s = s + " uiOrientation";
            }
            if(s.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application(this.execution, this.customAttributes, this.background, ((int)this.uiOrientation), null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setBackground(Boolean boolean0) {
            this.background = boolean0;
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setCustomAttributes(ImmutableList immutableList0) {
            this.customAttributes = immutableList0;
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setExecution(Execution crashlyticsReport$Session$Event$Application$Execution0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setUiOrientation(int v) {
        }
    }

    private final Boolean background;
    private final ImmutableList customAttributes;
    private final Execution execution;
    private final int uiOrientation;

    private AutoValue_CrashlyticsReport_Session_Event_Application(Execution crashlyticsReport$Session$Event$Application$Execution0, ImmutableList immutableList0, Boolean boolean0, int v) {
        this.execution = crashlyticsReport$Session$Event$Application$Execution0;
        this.customAttributes = immutableList0;
        this.background = boolean0;
        this.uiOrientation = v;
    }

    AutoValue_CrashlyticsReport_Session_Event_Application(Execution crashlyticsReport$Session$Event$Application$Execution0, ImmutableList immutableList0, Boolean boolean0, int v, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application.1 autoValue_CrashlyticsReport_Session_Event_Application$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application
    public Boolean getBackground() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application
    public ImmutableList getCustomAttributes() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application
    public Execution getExecution() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application
    public int getUiOrientation() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application
    public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application.1 {
    }

}

