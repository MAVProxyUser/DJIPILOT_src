package com.google.firebase.crashlytics.internal.report;

import com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable;
import com.google.firebase.crashlytics.internal.common.DataTransportState;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import java.io.File;
import java.util.List;

public class ReportUploader {
    public interface HandlingExceptionCheck {
        boolean isHandlingException();
    }

    public interface Provider {
        ReportUploader createReportUploader(AppSettingsData arg1);
    }

    public interface ReportFilesProvider {
        File[] getCompleteSessionFiles();

        File[] getNativeReportFiles();
    }

    class Worker extends BackgroundPriorityRunnable {
        private final boolean dataCollectionToken;
        private final float delay;
        private final List reports;

        Worker(ReportUploader reportUploader0, List list0, boolean z, float f) {
        }

        private void attemptUploadWithRetry(List list0, boolean z) {
        }

        @Override  // com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable
        public void onRun() {
        }
    }

    private static final short[] RETRY_INTERVALS;
    private final CreateReportSpiCall createReportCall;
    private final DataTransportState dataTransportState;
    private final String googleAppId;
    private final HandlingExceptionCheck handlingExceptionCheck;
    private final String organizationId;
    private final ReportManager reportManager;
    private Thread uploadThread;

    static {
    }

    public ReportUploader(String s, String s1, DataTransportState dataTransportState0, ReportManager reportManager0, CreateReportSpiCall createReportSpiCall0, HandlingExceptionCheck reportUploader$HandlingExceptionCheck0) {
    }

    static Thread access$002(ReportUploader reportUploader0, Thread thread0) {
    }

    static HandlingExceptionCheck access$100(ReportUploader reportUploader0) {
    }

    static short[] access$200() {
    }

    boolean isUploading() {
        return this.uploadThread != null;
    }

    public boolean uploadReport(Report report0, boolean z) {
    }

    public void uploadReportsAsync(List list0, boolean z, float f) {
    }
}

