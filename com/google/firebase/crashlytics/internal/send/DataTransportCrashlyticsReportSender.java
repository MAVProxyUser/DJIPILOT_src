package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;

public class DataTransportCrashlyticsReportSender {
    private static final String CRASHLYTICS_API_KEY;
    private static final String CRASHLYTICS_ENDPOINT;
    private static final String CRASHLYTICS_TRANSPORT_NAME;
    private static final Transformer DEFAULT_TRANSFORM;
    private static final CrashlyticsReportJsonTransform TRANSFORM;
    private final Transport transport;
    private final Transformer transportTransform;

    static {
    }

    DataTransportCrashlyticsReportSender(Transport transport0, Transformer transformer0) {
    }

    public static DataTransportCrashlyticsReportSender create(Context context0) {
    }

    static void lambda$sendReport$1(TaskCompletionSource taskCompletionSource0, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId0, Exception exception0) {
    }

    static byte[] lambda$static$0(CrashlyticsReport crashlyticsReport0) {
    }

    private static String mergeStrings(String s, String s1) {
    }

    public Task sendReport(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId0) {
    }
}

