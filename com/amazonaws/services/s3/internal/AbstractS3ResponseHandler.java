package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.model.ObjectMetadata;
import java.util.Set;

public abstract class AbstractS3ResponseHandler implements HttpResponseHandler {
    private static final Set IGNORED_HEADERS;
    private static final Log log;

    static {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public boolean needsConnectionLeftOpen() {
    }

    protected AmazonWebServiceResponse parseResponseMetadata(HttpResponse httpResponse0) {
    }

    protected void populateObjectMetadata(HttpResponse httpResponse0, ObjectMetadata objectMetadata0) {
    }
}

