package com.amazonaws.mobile.config;

import android.content.Context;
import org.json.JSONObject;

public class AWSConfiguration {
    private static final String DEFAULT;
    private static final String DEFAULT_IDENTIFIER;
    private String configName;
    private JSONObject mJSONObject;

    public AWSConfiguration(Context context0) {
    }

    public AWSConfiguration(Context context0, int v) {
    }

    public AWSConfiguration(Context context0, int v, String s) {
    }

    public AWSConfiguration(JSONObject jSONObject0) {
    }

    public AWSConfiguration(JSONObject jSONObject0, String s) {
        if(jSONObject0 != null) {
            this.configName = s;
            this.mJSONObject = jSONObject0;
            return;
        }
        throw new IllegalArgumentException("JSONObject cannot be null.");
    }

    private static int getConfigResourceId(Context context0) {
    }

    public String getConfiguration() {
    }

    public String getUserAgent() {
    }

    public JSONObject optJsonObject(String s) {
    }

    private void readInputJson(Context context0, int v) {
    }

    public void setConfiguration(String s) {
    }

    @Override
    public String toString() {
    }
}

