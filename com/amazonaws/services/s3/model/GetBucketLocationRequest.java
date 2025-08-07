package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetBucketLocationRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;

    public GetBucketLocationRequest(String s) {
    }

    public String getBucketName() {
    }

    public void setBucketName(String s) {
    }

    public GetBucketLocationRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }
}

