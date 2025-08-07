package com.amazonaws.http;

import com.amazonaws.AmazonServiceException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class JsonErrorResponseHandler implements HttpResponseHandler {
    public static final class JsonErrorResponse {
        private final String errorCode;
        private final Map map;
        private final String message;
        private final int statusCode;

        private JsonErrorResponse(int v, String s, Map map0) {
        }

        public static JsonErrorResponse fromResponse(HttpResponse httpResponse0) throws IOException {
        }

        public String get(String s) {
        }

        public String getErrorCode() {
        }

        public String getMessage() {
        }

        public int getStatusCode() {
        }
    }

    private static final int HTTP_STATUS_INTERNAL_SERVER_ERROR;
    private static final String X_AMZN_ERROR_TYPE;
    private final List unmarshallerList;

    public JsonErrorResponseHandler(List list0) {
    }

    public AmazonServiceException handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public boolean needsConnectionLeftOpen() {
    }

    private AmazonServiceException runErrorUnmarshallers(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
    }
}

