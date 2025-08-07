package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import java.io.IOException;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.params.HttpParams;

public class ApacheHttpClient implements HttpClient {
    private final org.apache.http.client.HttpClient httpClient;
    private HttpParams params;

    public ApacheHttpClient(ClientConfiguration clientConfiguration0) {
        this.params = null;
        this.httpClient = new HttpClientFactory().createHttpClient(clientConfiguration0);
        DefaultHttpRequestRetryHandler defaultHttpRequestRetryHandler0 = new DefaultHttpRequestRetryHandler(0, false);
        ((AbstractHttpClient)this.httpClient).setHttpRequestRetryHandler(((HttpRequestRetryHandler)defaultHttpRequestRetryHandler0));
        ((SSLSocketFactory)this.httpClient.getConnectionManager().getSchemeRegistry().getScheme("https").getSocketFactory()).setHostnameVerifier(SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    private HttpUriRequest createHttpRequest(HttpRequest httpRequest0) {
    }

    @Override  // com.amazonaws.http.HttpClient
    public HttpResponse execute(HttpRequest httpRequest0) throws IOException {
    }

    @Override  // com.amazonaws.http.HttpClient
    public void shutdown() {
    }
}

