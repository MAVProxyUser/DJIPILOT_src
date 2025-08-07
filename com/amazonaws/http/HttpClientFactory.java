package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

class HttpClientFactory {
    static final class LocationHeaderNotRequiredRedirectHandler extends DefaultRedirectHandler {
        private LocationHeaderNotRequiredRedirectHandler() {
        }

        LocationHeaderNotRequiredRedirectHandler(com.amazonaws.http.HttpClientFactory.1 httpClientFactory$10) {
        }

        public boolean isRedirectRequested(HttpResponse httpResponse0, HttpContext httpContext0) {
        }
    }

    private static final int HTTPS_PORT;
    private static final int HTTP_PORT;

    public HttpClient createHttpClient(ClientConfiguration clientConfiguration0) {
    }

    class com.amazonaws.http.HttpClientFactory.1 {
    }

}

