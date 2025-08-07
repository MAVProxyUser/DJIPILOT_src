package com.google.firebase.crashlytics.internal.report.network;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;
import com.google.firebase.crashlytics.internal.report.model.Report;

public class NativeCreateReportSpiCall extends AbstractSpiCall implements CreateReportSpiCall {
    private static final String APP_META_FILE_MULTIPART_PARAM;
    private static final String BINARY_IMAGES_FILE_MULTIPART_PARAM;
    private static final String DEVICE_META_FILE_MULTIPART_PARAM;
    private static final String GZIP_FILE_CONTENT_TYPE;
    private static final String KEYS_FILE_MULTIPART_PARAM;
    private static final String LOGS_FILE_MULTIPART_PARAM;
    private static final String METADATA_FILE_MULTIPART_PARAM;
    private static final String MINIDUMP_FILE_MULTIPART_PARAM;
    static final String ORGANIZATION_IDENTIFIER_PARAM;
    private static final String OS_META_FILE_MULTIPART_PARAM;
    private static final String REPORT_IDENTIFIER_PARAM;
    private static final String SESSION_META_FILE_MULTIPART_PARAM;
    private static final String USER_META_FILE_MULTIPART_PARAM;
    private final String version;

    public NativeCreateReportSpiCall(String s, String s1, HttpRequestFactory httpRequestFactory0, String s2) {
    }

    private HttpRequest applyHeadersTo(HttpRequest httpRequest0, String s) {
    }

    private HttpRequest applyMultipartDataTo(HttpRequest httpRequest0, String s, Report report0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    public boolean invoke(CreateReportRequest createReportRequest0, boolean z) {
    }
}

