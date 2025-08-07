package com.google.firebase.crashlytics.internal.report.network;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;
import com.google.firebase.crashlytics.internal.report.model.Report;

public class DefaultCreateReportSpiCall extends AbstractSpiCall implements CreateReportSpiCall {
    static final String FILE_CONTENT_TYPE;
    static final String FILE_PARAM;
    static final String IDENTIFIER_PARAM;
    static final String MULTI_FILE_PARAM;
    private final String version;

    DefaultCreateReportSpiCall(String s, String s1, HttpRequestFactory httpRequestFactory0, HttpMethod httpMethod0, String s2) {
    }

    public DefaultCreateReportSpiCall(String s, String s1, HttpRequestFactory httpRequestFactory0, String s2) {
    }

    private HttpRequest applyHeadersTo(HttpRequest httpRequest0, CreateReportRequest createReportRequest0) {
    }

    private HttpRequest applyMultipartDataTo(HttpRequest httpRequest0, Report report0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    public boolean invoke(CreateReportRequest createReportRequest0, boolean z) {
    }
}

