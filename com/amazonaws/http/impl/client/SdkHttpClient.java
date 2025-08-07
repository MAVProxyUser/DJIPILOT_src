package com.amazonaws.http.impl.client;

import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpRequestExecutor;

public class SdkHttpClient extends DefaultHttpClient {
    public SdkHttpClient(ClientConnectionManager clientConnectionManager0, HttpParams httpParams0) {
    }

    protected HttpRequestExecutor createRequestExecutor() {
    }
}

