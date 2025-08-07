package com.amazonaws;

import java.util.Map;

public class ResponseMetadata {
    public static final String AWS_REQUEST_ID;
    protected final Map metadata;

    public ResponseMetadata(ResponseMetadata responseMetadata0) {
    }

    public ResponseMetadata(Map map0) {
    }

    public String getRequestId() {
        return (String)this.metadata.get("AWS_REQUEST_ID");
    }

    @Override
    public String toString() {
    }
}

