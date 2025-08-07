package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteObjectRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private boolean isRequesterPays;
    private String key;

    public DeleteObjectRequest(String s, String s1) {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
        this.key = s;
    }

    public void setRequesterPays(boolean z) {
    }

    public DeleteObjectRequest withBucketName(String s) {
    }

    public DeleteObjectRequest withKey(String s) {
    }

    public DeleteObjectRequest withRequesterPays(boolean z) {
    }
}

