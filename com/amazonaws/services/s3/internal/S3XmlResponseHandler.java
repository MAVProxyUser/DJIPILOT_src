package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.transform.Unmarshaller;
import java.util.Map;

public class S3XmlResponseHandler extends AbstractS3ResponseHandler {
    private static final Log log;
    private Map responseHeaders;
    private Unmarshaller responseUnmarshaller;

    static {
    }

    public S3XmlResponseHandler(Unmarshaller unmarshaller0) {
    }

    public Map getResponseHeaders() {
    }

    public AmazonWebServiceResponse handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
    }
}

