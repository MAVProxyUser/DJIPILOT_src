package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.HttpParams;

class ConnectionManagerFactory {
    private static final int DEFAULT_HTTPS_PORT;
    private static final int DEFAULT_HTTP_PORT;

    public static ThreadSafeClientConnManager createThreadSafeClientConnManager(ClientConfiguration clientConfiguration0, HttpParams httpParams0) {
    }
}

