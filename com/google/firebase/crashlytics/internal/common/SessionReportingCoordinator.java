package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.Executor;

class SessionReportingCoordinator implements CrashlyticsLifecycleEvents {
    private static final int EVENT_THREAD_IMPORTANCE;
    private static final String EVENT_TYPE_CRASH;
    private static final String EVENT_TYPE_LOGGED;
    private static final int MAX_CHAINED_EXCEPTION_DEPTH;
    private String currentSessionId;
    private final CrashlyticsReportDataCapture dataCapture;
    private final LogFileManager logFileManager;
    private final UserMetadata reportMetadata;
    private final CrashlyticsReportPersistence reportPersistence;
    private final DataTransportCrashlyticsReportSender reportsSender;

    SessionReportingCoordinator(CrashlyticsReportDataCapture crashlyticsReportDataCapture0, CrashlyticsReportPersistence crashlyticsReportPersistence0, DataTransportCrashlyticsReportSender dataTransportCrashlyticsReportSender0, LogFileManager logFileManager0, UserMetadata userMetadata0) {
    }

    static boolean access$lambda$0(SessionReportingCoordinator sessionReportingCoordinator0, Task task0) {
    }

    public static SessionReportingCoordinator create(Context context0, IdManager idManager0, FileStore fileStore0, AppData appData0, LogFileManager logFileManager0, UserMetadata userMetadata0, StackTraceTrimmingStrategy stackTraceTrimmingStrategy0, SettingsDataProvider settingsDataProvider0) {
    }

    public void finalizeSessionWithNativeEvent(String s, List list0) {
    }

    public void finalizeSessions(long v) {
        this.reportPersistence.finalizeReports(this.currentSessionId, v);
    }

    private static List getSortedCustomAttributes(Map map0) {
        List list0 = new ArrayList();
        ((ArrayList)list0).ensureCapacity(map0.size());
        for(Object object0: map0.entrySet()) {
            ((ArrayList)list0).add(CustomAttribute.builder().setKey(((String)((Map.Entry)object0).getKey())).setValue(((String)((Map.Entry)object0).getValue())).build());
        }
        Collections.sort(list0, SessionReportingCoordinator..Lambda.2.lambdaFactory$());
        return list0;
    }

    static int lambda$getSortedCustomAttributes$0(CustomAttribute crashlyticsReport$CustomAttribute0, CustomAttribute crashlyticsReport$CustomAttribute1) {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsLifecycleEvents
    public void onBeginSession(String s, long v) {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsLifecycleEvents
    public void onCustomKey(String s, String s1) {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsLifecycleEvents
    public void onEndSession() {
        this.currentSessionId = null;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsLifecycleEvents
    public void onLog(long v, String s) {
    }

    private boolean onReportSendComplete(Task task0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsLifecycleEvents
    public void onUserId(String s) {
    }

    private void persistEvent(Throwable throwable0, Thread thread0, String s, long v, boolean z) {
    }

    public void persistFatalEvent(Throwable throwable0, Thread thread0, long v) {
    }

    public void persistNonFatalEvent(Throwable throwable0, Thread thread0, long v) {
        this.persistEvent(throwable0, thread0, "error", v, false);
    }

    public void persistUserId() {
    }

    public void removeAllReports() {
    }

    Task sendReports(Executor executor0, DataTransportState dataTransportState0) {
    }
}

