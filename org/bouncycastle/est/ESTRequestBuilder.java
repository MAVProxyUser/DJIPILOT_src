package org.bouncycastle.est;

import java.net.URL;

public class ESTRequestBuilder {
    ESTClient client;
    private byte[] data;
    private Headers headers;
    ESTHijacker hijacker;
    ESTSourceConnectionListener listener;
    private final String method;
    private URL url;

    public ESTRequestBuilder(String s, URL uRL0) {
    }

    public ESTRequestBuilder(ESTRequest eSTRequest0) {
    }

    public ESTRequestBuilder addHeader(String s, String s1) {
    }

    public ESTRequest build() {
        return new ESTRequest(this.method, this.url, this.data, this.hijacker, this.listener, this.headers, this.client);
    }

    public ESTRequestBuilder setHeader(String s, String s1) {
    }

    public ESTRequestBuilder withClient(ESTClient eSTClient0) {
    }

    public ESTRequestBuilder withConnectionListener(ESTSourceConnectionListener eSTSourceConnectionListener0) {
    }

    public ESTRequestBuilder withData(byte[] arr_b) {
    }

    public ESTRequestBuilder withHijacker(ESTHijacker eSTHijacker0) {
    }

    public ESTRequestBuilder withURL(URL uRL0) {
    }
}

