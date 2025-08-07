package com.amazonaws.http;

import java.io.InputStream;
import java.net.URI;
import java.util.Map;

public class HttpRequest {
    private final InputStream content;
    private final Map headers;
    private boolean isStreaming;
    private final String method;
    private URI uri;

    public HttpRequest(String s, URI uRI0) {
    }

    public HttpRequest(String s, URI uRI0, Map map0, InputStream inputStream0) {
    }

    public InputStream getContent() {
    }

    public long getContentLength() {
    }

    public Map getHeaders() {
    }

    public String getMethod() {
    }

    public URI getUri() {
        return this.uri;
    }

    public boolean isStreaming() {
    }

    public void setStreaming(boolean z) {
    }

    void setUri(URI uRI0) {
    }
}

