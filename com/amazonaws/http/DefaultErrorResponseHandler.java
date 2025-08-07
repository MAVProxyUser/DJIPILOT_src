package com.amazonaws.http;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.logging.Log;
import java.util.List;

public class DefaultErrorResponseHandler implements HttpResponseHandler {
    private static final Log log;
    private List unmarshallerList;

    static {
    }

    public DefaultErrorResponseHandler(List list0) {
    }

    public AmazonServiceException handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
        return this.handle(httpResponse0);
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public boolean needsConnectionLeftOpen() {
    }

    private AmazonServiceException newAmazonServiceException(String s, HttpResponse httpResponse0, Exception exception0) {
    }
}

