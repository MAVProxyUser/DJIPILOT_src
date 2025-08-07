package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GenericBucketRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;

    public GenericBucketRequest(String s) {
    }

    public String getBucket() {
    }

    public String getBucketName() {
    }

    public void setBucketName(String s) {
    }

    public GenericBucketRequest withBucketName(String s) {
    }
}

