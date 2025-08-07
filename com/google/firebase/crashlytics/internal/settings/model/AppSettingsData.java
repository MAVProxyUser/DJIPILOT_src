package com.google.firebase.crashlytics.internal.settings.model;

public class AppSettingsData {
    public static final String STATUS_ACTIVATED;
    public static final String STATUS_CONFIGURED;
    public static final String STATUS_NEW;
    public final String bundleId;
    public final int nativeReportUploadVariant;
    public final String ndkReportsUrl;
    public final String organizationId;
    public final int reportUploadVariant;
    public final String reportsUrl;
    public final String status;
    public final boolean updateRequired;
    public final String url;

    public AppSettingsData(String s, String s1, String s2, String s3, String s4, String s5, boolean z, int v, int v1) {
        this.status = s;
        this.url = s1;
        this.reportsUrl = s2;
        this.ndkReportsUrl = s3;
        this.bundleId = s4;
        this.organizationId = s5;
        this.updateRequired = z;
        this.reportUploadVariant = v;
        this.nativeReportUploadVariant = v1;
    }

    public AppSettingsData(String s, String s1, String s2, String s3, boolean z) {
    }
}

