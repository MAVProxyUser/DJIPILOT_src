package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteBucketRequest extends AmazonWebServiceRequest implements S3AccelerateUnsupported, Serializable {
    private String bucketName;

    public DeleteBucketRequest(String s) {
    }

    public String getBucketName() {
    }

    public void setBucketName(String s) {
    }
}

