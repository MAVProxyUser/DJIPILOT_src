package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.HttpClient;

class HttpClientWrappingInputStream extends SdkFilterInputStream {
    private final HttpClient client;

    public HttpClientWrappingInputStream(HttpClient httpClient0, InputStream inputStream0) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void close() throws IOException {
    }
}

