package com.google.firebase.crashlytics.internal.send;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;

final class DataTransportCrashlyticsReportSender..Lambda.1 implements TransportScheduleCallback {
    private final TaskCompletionSource arg$1;
    private final CrashlyticsReportWithSessionId arg$2;

    private DataTransportCrashlyticsReportSender..Lambda.1(TaskCompletionSource taskCompletionSource0, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId0) {
    }

    public static TransportScheduleCallback lambdaFactory$(TaskCompletionSource taskCompletionSource0, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId0) {
        return new DataTransportCrashlyticsReportSender..Lambda.1(taskCompletionSource0, crashlyticsReportWithSessionId0);
    }

    @Override  // com.google.android.datatransport.TransportScheduleCallback
    public void onSchedule(Exception exception0) {
    }
}

