package com.amazonaws.transform;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.util.json.AwsJsonReader;

public class JsonUnmarshallerContext {
    private final HttpResponse httpResponse;
    private final AwsJsonReader reader;

    public JsonUnmarshallerContext(AwsJsonReader awsJsonReader0) {
    }

    public JsonUnmarshallerContext(AwsJsonReader awsJsonReader0, HttpResponse httpResponse0) {
    }

    public String getHeader(String s) {
    }

    public HttpResponse getHttpResponse() {
    }

    public AwsJsonReader getReader() {
    }
}

