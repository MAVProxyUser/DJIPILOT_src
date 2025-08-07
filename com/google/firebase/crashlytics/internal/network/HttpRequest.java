package com.google.firebase.crashlytics.internal.network;

import java.io.File;
import java.io.IOException;
import java.util.Map.Entry;
import java.util.Map;
import okhttp3.MultipartBody.Builder;
import okhttp3.OkHttpClient;
import okhttp3.Request;

public class HttpRequest {
    private static final OkHttpClient CLIENT;
    private static final int DEFAULT_TIMEOUT_MS;
    private Builder bodyBuilder;
    private final Map headers;
    private final HttpMethod method;
    private final Map queryParams;
    private final String url;

    static {
    }

    public HttpRequest(HttpMethod httpMethod0, String s, Map map0) {
    }

    private Request build() {
    }

    public HttpResponse execute() throws IOException {
        Request request0 = this.build();
        return HttpResponse.create(HttpRequest.CLIENT.newCall(request0).execute());
    }

    private Builder getOrCreateBodyBuilder() {
    }

    public HttpRequest header(String s, String s1) {
    }

    public HttpRequest header(Map.Entry map$Entry0) {
    }

    public String method() {
    }

    public HttpRequest part(String s, String s1) {
    }

    public HttpRequest part(String s, String s1, String s2, File file0) {
    }
}

