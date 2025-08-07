package org.bouncycastle.est;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;

public class ESTRequest {
    final byte[] data;
    final ESTClient estClient;
    Headers headers;
    final ESTHijacker hijacker;
    final ESTSourceConnectionListener listener;
    final String method;
    final URL url;

    ESTRequest(String s, URL uRL0, byte[] arr_b, ESTHijacker eSTHijacker0, ESTSourceConnectionListener eSTSourceConnectionListener0, Headers httpUtil$Headers0, ESTClient eSTClient0) {
    }

    public ESTClient getClient() {
    }

    public Map getHeaders() {
    }

    public ESTHijacker getHijacker() {
    }

    public ESTSourceConnectionListener getListener() {
    }

    public String getMethod() {
    }

    public URL getURL() {
    }

    public void writeData(OutputStream outputStream0) throws IOException {
    }
}

