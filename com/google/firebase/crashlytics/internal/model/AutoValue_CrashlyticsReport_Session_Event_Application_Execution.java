package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution extends Execution {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder {
        private ImmutableList binaries;
        private Exception exception;
        private Signal signal;
        private ImmutableList threads;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Builder
        public Execution build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setBinaries(ImmutableList immutableList0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setException(Exception crashlyticsReport$Session$Event$Application$Execution$Exception0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setSignal(Signal crashlyticsReport$Session$Event$Application$Execution$Signal0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setThreads(ImmutableList immutableList0) {
        }
    }

    private final ImmutableList binaries;
    private final Exception exception;
    private final Signal signal;
    private final ImmutableList threads;

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution(ImmutableList immutableList0, Exception crashlyticsReport$Session$Event$Application$Execution$Exception0, Signal crashlyticsReport$Session$Event$Application$Execution$Signal0, ImmutableList immutableList1) {
    }

    AutoValue_CrashlyticsReport_Session_Event_Application_Execution(ImmutableList immutableList0, Exception crashlyticsReport$Session$Event$Application$Execution$Exception0, Signal crashlyticsReport$Session$Event$Application$Execution$Signal0, ImmutableList immutableList1, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution.1 autoValue_CrashlyticsReport_Session_Event_Application_Execution$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution
    public ImmutableList getBinaries() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution
    public Exception getException() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution
    public Signal getSignal() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Application$Execution
    public ImmutableList getThreads() {
    }

    @Override
    public int hashCode() {
        return (((this.threads.hashCode() ^ 1000003) * 1000003 ^ this.exception.hashCode()) * 1000003 ^ this.signal.hashCode()) * 1000003 ^ this.binaries.hashCode();
    }

    @Override
    public String toString() {
        return "Execution{threads=" + this.threads + ", exception=" + this.exception + ", signal=" + this.signal + ", binaries=" + this.binaries + "}";
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution.1 {
    }

}

