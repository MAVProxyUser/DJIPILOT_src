package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import java.util.Map;
import java.util.regex.Pattern;

public abstract class AbstractSpiCall {
    public static final String ACCEPT_JSON_VALUE;
    public static final String ANDROID_CLIENT_TYPE;
    public static final String CRASHLYTICS_USER_AGENT;
    public static final String HEADER_ACCEPT;
    public static final String HEADER_CLIENT_TYPE;
    public static final String HEADER_CLIENT_VERSION;
    public static final String HEADER_DEVELOPER_TOKEN;
    public static final String HEADER_GOOGLE_APP_ID;
    public static final String HEADER_ORG_ID;
    public static final String HEADER_REQUEST_ID;
    public static final String HEADER_USER_AGENT;
    private static final Pattern PROTOCOL_AND_HOST_PATTERN;
    private final HttpMethod method;
    private final String protocolAndHostOverride;
    private final HttpRequestFactory requestFactory;
    private final String url;

    static {
    }

    public AbstractSpiCall(String s, String s1, HttpRequestFactory httpRequestFactory0, HttpMethod httpMethod0) {
    }

    protected HttpRequest getHttpRequest() {
    }

    protected HttpRequest getHttpRequest(Map map0) {
    }

    protected String getUrl() {
    }

    private String overrideProtocolAndHost(String s) {
        return CommonUtils.isNullOrEmpty(this.protocolAndHostOverride) ? s : AbstractSpiCall.PROTOCOL_AND_HOST_PATTERN.matcher(s).replaceFirst(this.protocolAndHostOverride);
    }
}

