package com.amazonaws.http;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

public class HttpResponse {
    public static class Builder {
        private InputStream content;
        private final Map headers;
        private int statusCode;
        private String statusText;

        public HttpResponse build() {
            return new HttpResponse(this.statusText, this.statusCode, Collections.unmodifiableMap(this.headers), this.content, null);
        }

        public Builder content(InputStream inputStream0) {
        }

        public Builder header(String s, String s1) {
        }

        public Builder statusCode(int v) {
        }

        public Builder statusText(String s) {
        }
    }

    private InputStream content;
    private final Map headers;
    private final InputStream rawContent;
    private final int statusCode;
    private final String statusText;

    private HttpResponse(String s, int v, Map map0, InputStream inputStream0) {
    }

    HttpResponse(String s, int v, Map map0, InputStream inputStream0, com.amazonaws.http.HttpResponse.1 httpResponse$10) {
        this(s, v, map0, inputStream0);
    }

    public static Builder builder() {
    }

    public InputStream getContent() throws IOException {
    }

    public Map getHeaders() {
    }

    public InputStream getRawContent() throws IOException {
    }

    public int getStatusCode() {
    }

    public String getStatusText() {
    }

    class com.amazonaws.http.HttpResponse.1 {
    }

}

