package com.google.firebase.crashlytics.internal.settings.network;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.network.HttpResponse;
import com.google.firebase.crashlytics.internal.settings.model.SettingsRequest;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

public class DefaultSettingsSpiCall extends AbstractSpiCall implements SettingsSpiCall {
    static final String BUILD_VERSION_PARAM;
    static final String DISPLAY_VERSION_PARAM;
    static final String HEADER_DEVICE_MODEL;
    static final String HEADER_INSTALLATION_ID;
    static final String HEADER_OS_BUILD_VERSION;
    static final String HEADER_OS_DISPLAY_VERSION;
    static final String INSTANCE_PARAM;
    static final String SOURCE_PARAM;
    private Logger logger;

    public DefaultSettingsSpiCall(String s, String s1, HttpRequestFactory httpRequestFactory0) {
    }

    DefaultSettingsSpiCall(String s, String s1, HttpRequestFactory httpRequestFactory0, HttpMethod httpMethod0, Logger logger0) {
    }

    private HttpRequest applyHeadersTo(HttpRequest httpRequest0, SettingsRequest settingsRequest0) {
    }

    private void applyNonNullHeader(HttpRequest httpRequest0, String s, String s1) {
    }

    private JSONObject getJsonObjectFrom(String s) {
    }

    private Map getQueryParamsFor(SettingsRequest settingsRequest0) {
    }

    JSONObject handleResponse(HttpResponse httpResponse0) {
        int v = httpResponse0.code();
        this.logger.d("Settings result was: " + v);
        if(this.requestWasSuccessful(v)) {
            return this.getJsonObjectFrom(httpResponse0.body());
        }
        this.logger.e("Failed to retrieve settings from " + this.getUrl());
        return null;
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall
    public JSONObject invoke(SettingsRequest settingsRequest0, boolean z) {
        if(z) {
            try {
                Map map0 = this.getQueryParamsFor(settingsRequest0);
                HttpRequest httpRequest0 = this.applyHeadersTo(this.getHttpRequest(map0), settingsRequest0);
                this.logger.d("Requesting settings from " + this.getUrl());
                this.logger.d("Settings query params were: " + map0);
                HttpResponse httpResponse0 = httpRequest0.execute();
                this.logger.d("Settings request ID: " + httpResponse0.header("X-REQUEST-ID"));
                return this.handleResponse(httpResponse0);
            }
            catch(IOException iOException0) {
                this.logger.e("Settings request failed.", iOException0);
                return null;
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }

    boolean requestWasSuccessful(int v) {
    }
}

