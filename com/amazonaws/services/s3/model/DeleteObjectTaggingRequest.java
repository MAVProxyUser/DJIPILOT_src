package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteObjectTaggingRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String key;
    private String versionId;

    public DeleteObjectTaggingRequest(String s, String s1) {
        this.bucketName = s;
        this.key = s1;
    }

    public String getBucketName() {
    }

    public String getKey() {
        return this.key;
    }

    public String getVersionId() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setVersionId(String s) {
    }

    public DeleteObjectTaggingRequest withBucketName(String s) {
    }

    public DeleteObjectTaggingRequest withKey(String s) {
    }

    public DeleteObjectTaggingRequest withVersionId(String s) {
        this.setVersionId(s);
        return this;
    }
}

