package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonServiceException.ErrorType;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import java.io.IOException;

public class S3ErrorResponseHandler implements HttpResponseHandler {
    private static final int HTTP_INTERNAL_FAILURE_STATUS_CODE;
    private static final Log log;

    static {
    }

    private ErrorType errorTypeOf(int v) {
    }

    public AmazonServiceException handle(HttpResponse httpResponse0) throws IOException {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public boolean needsConnectionLeftOpen() {
    }

    private AmazonS3Exception newAmazonS3Exception(String s, HttpResponse httpResponse0) {
    }
}

