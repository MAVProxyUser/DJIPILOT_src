package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteVersionRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String key;
    private MultiFactorAuthentication mfa;
    private String versionId;

    public DeleteVersionRequest(String s, String s1, String s2) {
    }

    public DeleteVersionRequest(String s, String s1, String s2, MultiFactorAuthentication multiFactorAuthentication0) {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public MultiFactorAuthentication getMfa() {
    }

    public String getVersionId() {
        return this.versionId;
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setMfa(MultiFactorAuthentication multiFactorAuthentication0) {
    }

    public void setVersionId(String s) {
        this.versionId = s;
    }

    public DeleteVersionRequest withBucketName(String s) {
    }

    public DeleteVersionRequest withKey(String s) {
    }

    public DeleteVersionRequest withMfa(MultiFactorAuthentication multiFactorAuthentication0) {
    }

    public DeleteVersionRequest withVersionId(String s) {
    }
}

