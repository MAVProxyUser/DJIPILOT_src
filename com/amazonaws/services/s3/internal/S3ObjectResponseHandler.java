package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;

public class S3ObjectResponseHandler extends AbstractS3ResponseHandler {
    public AmazonWebServiceResponse handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
        return this.handle(httpResponse0);
    }

    @Override  // com.amazonaws.services.s3.internal.AbstractS3ResponseHandler
    public boolean needsConnectionLeftOpen() {
        return true;
    }
}

