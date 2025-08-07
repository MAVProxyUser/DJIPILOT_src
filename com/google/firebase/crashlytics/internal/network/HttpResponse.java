package com.google.firebase.crashlytics.internal.network;

import java.io.IOException;
import okhttp3.Headers;
import okhttp3.Response;

public class HttpResponse {
    private String body;
    private int code;
    private Headers headers;

    HttpResponse(int v, String s, Headers headers0) {
        this.code = v;
        this.body = s;
        this.headers = headers0;
    }

    public String body() {
    }

    public int code() {
    }

    static HttpResponse create(Response response0) throws IOException {
        return response0.body() == null ? new HttpResponse(response0.code(), null, response0.headers()) : new HttpResponse(response0.code(), response0.body().string(), response0.headers());
    }

    public String header(String s) {
    }
}

