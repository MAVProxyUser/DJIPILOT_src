package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetBucketPolicyRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;

    public GetBucketPolicyRequest(String s) {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public void setBucketName(String s) {
    }

    public GetBucketPolicyRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }
}

