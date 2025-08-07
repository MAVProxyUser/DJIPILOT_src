package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import java.util.Map;

public class CrashlyticsReportDataCapture {
    private static final Map ARCHITECTURES_BY_NAME;
    private static final String GENERATOR;
    private static final int GENERATOR_TYPE;
    private static final int REPORT_ANDROID_PLATFORM;
    private static final int SESSION_ANDROID_PLATFORM;
    private static final String SIGNAL_DEFAULT;
    private final AppData appData;
    private final Context context;
    private final IdManager idManager;
    private final StackTraceTrimmingStrategy stackTraceTrimmingStrategy;

    static {
    }

    public CrashlyticsReportDataCapture(Context context0, IdManager idManager0, AppData appData0, StackTraceTrimmingStrategy stackTraceTrimmingStrategy0) {
    }

    private Builder buildReportData() {
        return CrashlyticsReport.builder().setSdkVersion("17.1.1").setGmpAppId(this.appData.googleAppId).setInstallationUuid(this.idManager.getCrashlyticsInstallId()).setBuildVersion(this.appData.versionCode).setDisplayVersion(this.appData.versionName).setPlatform(4);
    }

    public Event captureEventData(Throwable throwable0, Thread thread0, String s, long v, int v1, int v2, boolean z) {
    }

    public CrashlyticsReport captureReportData() {
    }

    public CrashlyticsReport captureReportData(String s, long v) {
        return this.buildReportData().setSession(this.populateSessionData(s, v)).build();
    }

    private static int getDeviceArchitecture() {
    }

    private BinaryImage populateBinaryImageData() {
        return BinaryImage.builder().setBaseAddress(0L).setSize(0L).setName(this.appData.packageName).setUuid(this.appData.buildId).build();
    }

    private ImmutableList populateBinaryImagesList() {
        return ImmutableList.from(new BinaryImage[]{this.populateBinaryImageData()});
    }

    private Application populateEventApplicationData(int v, TrimmedThrowableData trimmedThrowableData0, Thread thread0, int v1, int v2, boolean z) {
    }

    private Device populateEventDeviceData(int v) {
    }

    private Exception populateExceptionData(TrimmedThrowableData trimmedThrowableData0, int v, int v1) {
    }

    private Exception populateExceptionData(TrimmedThrowableData trimmedThrowableData0, int v, int v1, int v2) {
    }

    private Execution populateExecutionData(TrimmedThrowableData trimmedThrowableData0, Thread thread0, int v, int v1, boolean z) {
        return Execution.builder().setThreads(this.populateThreadsList(trimmedThrowableData0, thread0, v, z)).setException(this.populateExceptionData(trimmedThrowableData0, v, v1)).setSignal(this.populateSignalData()).setBinaries(this.populateBinaryImagesList()).build();
    }

    private Frame populateFrameData(StackTraceElement stackTraceElement0, com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0) {
    }

    private ImmutableList populateFramesList(StackTraceElement[] arr_stackTraceElement, int v) {
    }

    private com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application populateSessionApplicationData() {
        return com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.builder().setIdentifier(this.idManager.getAppIdentifier()).setVersion(this.appData.versionCode).setDisplayVersion(this.appData.versionName).setInstallationUuid(this.idManager.getCrashlyticsInstallId()).build();
    }

    private Session populateSessionData(String s, long v) {
    }

    private com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device populateSessionDeviceData() {
    }

    private OperatingSystem populateSessionOperatingSystemData() {
    }

    private Signal populateSignalData() {
    }

    private com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread populateThreadData(Thread thread0, StackTraceElement[] arr_stackTraceElement) {
    }

    private com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread populateThreadData(Thread thread0, StackTraceElement[] arr_stackTraceElement, int v) {
    }

    private ImmutableList populateThreadsList(TrimmedThrowableData trimmedThrowableData0, Thread thread0, int v, boolean z) {
    }
}

