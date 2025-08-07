package com.amazonaws.services.s3.internal;

import com.amazonaws.http.HttpResponse;

public class S3VersionHeaderHandler implements HeaderHandler {
    public void handle(S3VersionResult s3VersionResult0, HttpResponse httpResponse0) {
        s3VersionResult0.setVersionId(((String)httpResponse0.getHeaders().get("x-amz-version-id")));
    }

    @Override  // com.amazonaws.services.s3.internal.HeaderHandler
    public void handle(Object object0, HttpResponse httpResponse0) {
    }
}

