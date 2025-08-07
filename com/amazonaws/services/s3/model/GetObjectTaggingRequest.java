package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetObjectTaggingRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String key;
    private String versionId;

    public GetObjectTaggingRequest(String s, String s1) {
    }

    public GetObjectTaggingRequest(String s, String s1, String s2) {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public String getVersionId() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setVersionId(String s) {
        this.versionId = s;
    }

    public GetObjectTaggingRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public GetObjectTaggingRequest withKey(String s) {
    }

    public GetObjectTaggingRequest withVersionId(String s) {
    }
}

