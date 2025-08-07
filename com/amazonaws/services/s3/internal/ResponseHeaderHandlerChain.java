package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.transform.Unmarshaller;
import java.util.List;

public class ResponseHeaderHandlerChain extends S3XmlResponseHandler {
    private final List headerHandlers;

    public ResponseHeaderHandlerChain(Unmarshaller unmarshaller0, HeaderHandler[] arr_headerHandler) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3XmlResponseHandler
    public AmazonWebServiceResponse handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.services.s3.internal.S3XmlResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
    }
}

