package com.amazonaws.http;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class JsonResponseHandler implements HttpResponseHandler {
    private static final Log log;
    public boolean needsConnectionLeftOpen;
    private Unmarshaller responseUnmarshaller;

    static {
        JsonResponseHandler.log = LogFactory.getLog("com.amazonaws.request");
    }

    public JsonResponseHandler(Unmarshaller unmarshaller0) {
    }

    public AmazonWebServiceResponse handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public boolean needsConnectionLeftOpen() {
    }

    protected void registerAdditionalMetadataExpressions(JsonUnmarshallerContext jsonUnmarshallerContext0) {
    }
}

