package net.tsz.afinal.http;

import java.io.IOException;
import net.tsz.afinal.http.entityhandler.StringEntityHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.protocol.HttpContext;

public class SyncRequestHandler {
    private String charset;
    private final AbstractHttpClient client;
    private final HttpContext context;
    private int executionCount;
    private final StringEntityHandler nJZ;

    public SyncRequestHandler(AbstractHttpClient abstractHttpClient0, HttpContext httpContext0, String s) {
        this.nJZ = new StringEntityHandler();
        this.executionCount = 0;
        this.client = abstractHttpClient0;
        this.context = httpContext0;
        this.charset = s;
    }

    private Object makeRequestWithRetries(HttpUriRequest httpUriRequest0) throws IOException {
    }

    public Object sendRequest(HttpUriRequest[] arr_httpUriRequest) {
    }
}

