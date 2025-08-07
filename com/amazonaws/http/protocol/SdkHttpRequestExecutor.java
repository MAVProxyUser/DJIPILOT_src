package com.amazonaws.http.protocol;

import java.io.IOException;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.HttpRequestExecutor;

public class SdkHttpRequestExecutor extends HttpRequestExecutor {
    protected HttpResponse doReceiveResponse(HttpRequest httpRequest0, HttpClientConnection httpClientConnection0, HttpContext httpContext0) throws HttpException, IOException {
    }

    protected HttpResponse doSendRequest(HttpRequest httpRequest0, HttpClientConnection httpClientConnection0, HttpContext httpContext0) throws IOException, HttpException {
    }
}

