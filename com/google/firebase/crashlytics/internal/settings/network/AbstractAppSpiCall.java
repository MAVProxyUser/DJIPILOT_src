package com.google.firebase.crashlytics.internal.settings.network;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.settings.model.AppRequestData;

abstract class AbstractAppSpiCall extends AbstractSpiCall implements AppSpiCall {
    public static final String APP_BUILD_VERSION_PARAM;
    public static final String APP_BUILT_SDK_VERSION_PARAM;
    public static final String APP_DISPLAY_VERSION_PARAM;
    public static final String APP_IDENTIFIER_PARAM;
    public static final String APP_INSTANCE_IDENTIFIER_PARAM;
    public static final String APP_MIN_SDK_VERSION_PARAM;
    public static final String APP_NAME_PARAM;
    public static final String APP_SOURCE_PARAM;
    public static final String ORGANIZATION_ID_PARAM;
    private final String version;

    public AbstractAppSpiCall(String s, String s1, HttpRequestFactory httpRequestFactory0, HttpMethod httpMethod0, String s2) {
    }

    private HttpRequest applyHeadersTo(HttpRequest httpRequest0, AppRequestData appRequestData0) {
        return httpRequest0.header("X-CRASHLYTICS-ORG-ID", appRequestData0.organizationId).header("X-CRASHLYTICS-GOOGLE-APP-ID", appRequestData0.googleAppId).header("X-CRASHLYTICS-API-CLIENT-TYPE", "android").header("X-CRASHLYTICS-API-CLIENT-VERSION", this.version);
    }

    private HttpRequest applyMultipartDataTo(HttpRequest httpRequest0, AppRequestData appRequestData0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.network.AppSpiCall
    public boolean invoke(AppRequestData appRequestData0, boolean z) {
    }
}

